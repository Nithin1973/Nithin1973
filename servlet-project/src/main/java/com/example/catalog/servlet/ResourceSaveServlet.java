package com.example.catalog.servlet;

import com.example.catalog.dao.ResourceDao;
import com.example.catalog.model.Resource;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;

@WebServlet(name = "ResourceSaveServlet", urlPatterns = "/resources/save")
public class ResourceSaveServlet extends HttpServlet {
  private static final long DEFAULT_ADMIN_ID = 1L;
  private final ResourceDao resourceDao = new ResourceDao();

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    Resource resource = new Resource();
    resource.setTitle(request.getParameter("title"));
    resource.setDescription(request.getParameter("description"));
    resource.setResourceType(request.getParameter("resourceType"));
    resource.setResourceUrl(request.getParameter("resourceUrl"));
    resource.setUpdatedAt(LocalDateTime.now());

    String idParam = request.getParameter("id");
    try {
      if (idParam == null || idParam.isBlank()) {
        resource.setCreatedBy(DEFAULT_ADMIN_ID);
        resourceDao.create(resource);
      } else {
        resource.setId(Long.parseLong(idParam));
        resourceDao.update(resource);
      }
    } catch (SQLException ex) {
      throw new ServletException("Unable to save resource", ex);
    }

    response.sendRedirect(request.getContextPath() + "/resources");
  }
}

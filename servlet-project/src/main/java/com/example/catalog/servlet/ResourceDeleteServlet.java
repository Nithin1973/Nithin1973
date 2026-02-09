package com.example.catalog.servlet;

import com.example.catalog.dao.ResourceDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "ResourceDeleteServlet", urlPatterns = "/resources/delete")
public class ResourceDeleteServlet extends HttpServlet {
  private final ResourceDao resourceDao = new ResourceDao();

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String idParam = request.getParameter("id");
    if (idParam != null && !idParam.isBlank()) {
      try {
        resourceDao.delete(Long.parseLong(idParam));
      } catch (SQLException ex) {
        throw new ServletException("Unable to delete resource", ex);
      }
    }

    response.sendRedirect(request.getContextPath() + "/resources");
  }
}

package com.example.catalog.servlet;

import com.example.catalog.dao.ResourceDao;
import com.example.catalog.model.Resource;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "ResourceFormServlet", urlPatterns = "/resources/form")
public class ResourceFormServlet extends HttpServlet {
  private final ResourceDao resourceDao = new ResourceDao();

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String idParam = request.getParameter("id");
    if (idParam != null) {
      try {
        Resource resource = resourceDao.findById(Long.parseLong(idParam));
        request.setAttribute("resource", resource);
      } catch (SQLException ex) {
        throw new ServletException("Unable to load resource", ex);
      }
    }

    RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/resource-form.jsp");
    dispatcher.forward(request, response);
  }
}

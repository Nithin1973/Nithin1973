package com.example.catalog.servlet;

import com.example.catalog.dao.ResourceDao;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "ResourceListServlet", urlPatterns = "/resources")
public class ResourceListServlet extends HttpServlet {
  private final ResourceDao resourceDao = new ResourceDao();

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    try {
      request.setAttribute("resources", resourceDao.findAll());
      RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/resources.jsp");
      dispatcher.forward(request, response);
    } catch (SQLException ex) {
      throw new ServletException("Unable to load resources", ex);
    }
  }
}

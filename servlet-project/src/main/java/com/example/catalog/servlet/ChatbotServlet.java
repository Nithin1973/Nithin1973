package com.example.catalog.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ChatbotServlet", urlPatterns = "/chatbot")
public class ChatbotServlet extends HttpServlet {
  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String question = request.getParameter("question");
    String message = "Ask about resources like notes, e-books, or videos to get recommendations.";

    if (question != null && !question.isBlank()) {
      message = "Thanks for asking! Try filtering by resource type or keyword in the catalog.";
    }

    response.setContentType("application/json");
    response.getWriter().write("{\"response\":\"" + message.replace("\"", "\\\"") + "\"}");
  }
}

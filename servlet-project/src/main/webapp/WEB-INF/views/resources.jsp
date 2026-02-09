<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Student Resource Catalog</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
  <header class="page-header">
    <div>
      <h1>AI-Enhanced Learning Resources</h1>
      <p>Centralized catalog for notes, e-books, videos, and references.</p>
    </div>
    <a class="primary-button" href="${pageContext.request.contextPath}/resources/form">Add Resource</a>
  </header>

  <section class="resource-grid">
    <c:forEach var="resource" items="${resources}">
      <article class="resource-card">
        <div class="resource-header">
          <span class="resource-type">${resource.resourceType}</span>
          <h2>${resource.title}</h2>
        </div>
        <p>${resource.description}</p>
        <c:if test="${not empty resource.resourceUrl}">
          <a class="resource-link" href="${resource.resourceUrl}" target="_blank" rel="noopener">Open Resource</a>
        </c:if>
        <div class="resource-actions">
          <a class="secondary-button" href="${pageContext.request.contextPath}/resources/form?id=${resource.id}">Edit</a>
          <form method="post" action="${pageContext.request.contextPath}/resources/delete">
            <input type="hidden" name="id" value="${resource.id}" />
            <button type="submit" class="danger-button">Delete</button>
          </form>
        </div>
      </article>
    </c:forEach>
    <c:if test="${empty resources}">
      <p class="empty-state">No resources added yet. Use “Add Resource” to get started.</p>
    </c:if>
  </section>

  <section class="chatbot-panel">
    <h2>Ask the AI Assistant</h2>
    <p>Describe what you are looking for and the assistant will guide you.</p>
    <form id="chatbot-form" action="${pageContext.request.contextPath}/chatbot">
      <input type="text" name="question" placeholder="Example: Find calculus video resources" required />
      <button type="submit" class="primary-button">Ask</button>
    </form>
    <div id="chatbot-response" class="chatbot-response"></div>
  </section>

  <script src="${pageContext.request.contextPath}/assets/js/chatbot.js"></script>
</body>
</html>

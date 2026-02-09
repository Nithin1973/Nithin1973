<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Resource Form</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
  <header class="page-header">
    <div>
      <h1>${resource == null ? "Add Resource" : "Edit Resource"}</h1>
      <p>Provide details for notes, e-books, or videos.</p>
    </div>
    <a class="secondary-button" href="${pageContext.request.contextPath}/resources">Back to Catalog</a>
  </header>

  <section class="form-panel">
    <form method="post" action="${pageContext.request.contextPath}/resources/save">
      <c:if test="${resource != null}">
        <input type="hidden" name="id" value="${resource.id}" />
      </c:if>
      <label>
        Title
        <input type="text" name="title" value="${resource.title}" required />
      </label>
      <label>
        Description
        <textarea name="description" rows="4">${resource.description}</textarea>
      </label>
      <label>
        Resource Type
        <select name="resourceType" required>
          <c:set var="selectedType" value="${resource.resourceType}" />
          <option value="NOTES" ${selectedType == "NOTES" ? "selected" : ""}>Notes</option>
          <option value="EBOOK" ${selectedType == "EBOOK" ? "selected" : ""}>E-Book</option>
          <option value="VIDEO" ${selectedType == "VIDEO" ? "selected" : ""}>Video</option>
          <option value="REFERENCE" ${selectedType == "REFERENCE" ? "selected" : ""}>Reference</option>
          <option value="OTHER" ${selectedType == "OTHER" ? "selected" : ""}>Other</option>
        </select>
      </label>
      <label>
        Resource Link
        <input type="url" name="resourceUrl" value="${resource.resourceUrl}" />
      </label>
      <button type="submit" class="primary-button">Save Resource</button>
    </form>
  </section>
</body>
</html>

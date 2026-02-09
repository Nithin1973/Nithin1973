# AI-Enhanced Student-Centric Learning Resources (Servlet Edition)

This folder contains a Java Servlet + JSP implementation outline for the learning resources catalog. It follows a simple MVC flow (Servlets → DAO → MySQL) and uses JSP + vanilla JavaScript for the frontend.

## Project structure

```
servlet-project/
├── database/
│   └── schema.sql
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/catalog/
│       │       ├── dao/
│       │       │   └── ResourceDao.java
│       │       ├── model/
│       │       │   └── Resource.java
│       │       ├── servlet/
│       │       │   ├── ChatbotServlet.java
│       │       │   ├── ResourceDeleteServlet.java
│       │       │   ├── ResourceFormServlet.java
│       │       │   ├── ResourceListServlet.java
│       │       │   └── ResourceSaveServlet.java
│       │       └── util/
│       │           └── DbConnection.java
│       └── webapp/
│           ├── assets/
│           │   ├── css/styles.css
│           │   └── js/chatbot.js
│           └── WEB-INF/
│               ├── views/
│               │   ├── resource-form.jsp
│               │   └── resources.jsp
│               └── web.xml
```

## How it works

- `ResourceListServlet` → loads all resources and renders the catalog.
- `ResourceFormServlet` → opens the add/edit page.
- `ResourceSaveServlet` → inserts or updates resources.
- `ResourceDeleteServlet` → deletes a resource.
- `ChatbotServlet` → stub endpoint for the AI assistant (responds with JSON).

## Setup notes

1. Create a MySQL database named `student_catalog` and run `database/schema.sql`.
2. Update credentials in `DbConnection.java`.
3. Package and deploy the WAR to a servlet container (Tomcat 9+).

# usersapp
Java Servlet and JSP web application on Tomcat 10.1 demonstrating frontend–backend integration, user CRUD (`UserServlet`, `ViewUsersServlet`, `DeleteUserServlet`), authentication (`LoginServlet`, `RegisterServlet`, `LogoutServlet`), and database initialization (`DBInitServlet`, `DBUtil`).

# HelloServletProject

A Java web application built with **Jakarta Servlets**, **JSP**, **HTML**, and **JDBC**, deployed on **Apache Tomcat 10.1**, demonstrating full frontend–backend integration and request/response lifecycle handling.

## Project Structure

```text
HelloServletProject/
└── src/main/
    ├── java/com/app/
    │   ├── model/User.java
    │   ├── servlet/
    │   │   ├── DBInitServlet.java
    │   │   ├── LoginServlet.java
    │   │   ├── RegisterServlet.java
    │   │   ├── LogoutServlet.java
    │   │   ├── UserServlet.java
    │   │   ├── ViewUsersServlet.java
    │   │   └── DeleteUserServlet.java
    │   └── util/DBUtil.java
    └── webapp/
        ├── WEB-INF/web.xml
        ├── login.html
        ├── register.html
        ├── dashboard.jsp
        └── users.jsp
```

## Frontend–Backend Flow

1. **Client Request:** Users submit forms or click action links from `login.html`, `register.html`, `dashboard.jsp`, or `users.jsp`.
2. **Servlet Routing:** `@WebServlet` endpoints (`LoginServlet`, `RegisterServlet`, `LogoutServlet`, `UserServlet`, `ViewUsersServlet`, `DeleteUserServlet`) process HTTP `GET`/`POST` requests.
3. **Persistence (`DBUtil` & `DBInitServlet`):** Servlets obtain connections via `DBUtil` and execute SQL queries against the `User` model.
4. **View Rendering (`forward` vs. `redirect`):**
   - `ViewUsersServlet` attaches data via `request.setAttribute(...)` and forwards to `users.jsp`.
   - Mutating actions redirect back to keep navigation clean on refresh.

## Tech Stack

- **Backend:** Java, Jakarta Servlet API, JDBC
- **Frontend:** HTML5, JSP
- **Server:** Apache Tomcat 10.1

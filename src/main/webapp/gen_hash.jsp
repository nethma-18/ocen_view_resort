<%@ page import="com.oceanview.util.PasswordUtil" %>
    <%@ page contentType="text/html;charset=UTF-8" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Password Hash Generator</title>
        </head>

        <body>
            <h1>Password Hash Generator (for setup only - delete after use)</h1>
            <form method="post">
                <label>Enter password to hash:</label>
                <input type="text" name="password" value="admin123" />
                <button type="submit">Generate Hash</button>
            </form>
            <% String pass=request.getParameter("password"); if (pass !=null && !pass.isEmpty()) { String
                hash=PasswordUtil.hashPassword(pass); out.println("<p><strong>Password:</strong> " + pass + "</p>");
                out.println("<p><strong>BCrypt Hash:</strong> " + hash + "</p>");
                out.println("<hr>");
                out.println("<p>Run this SQL to create the admin user:</p>");
                out.println("<pre>DELETE FROM users WHERE username = 'admin';\n");
        out.println("INSERT INTO users (username, password, full_name, role, email, is_active) VALUES\n");
        out.println("('admin', '" + hash + "', 'Administrator', 'ADMIN', 'admin@oceanview.com', 1);</pre>");
                }
                %>
        </body>

        </html>
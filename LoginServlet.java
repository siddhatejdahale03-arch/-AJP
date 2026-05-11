import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

/**
 * Servlet A: Accepts username and password from the client and displays them.
 * This servlet handles both GET and POST requests.
 * 
 * Usage:
 * - URL: http://localhost:8080/app/login?username=john&password=pass123
 * - Or submit an HTML form with POST method
 */
public class LoginServlet extends HttpServlet {
    
    /**
     * Handles GET requests - displays an HTML form and processes form data
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // Get parameters from request
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Login Servlet - GET Request</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f4; }");
        out.println(".container { background-color: white; padding: 30px; border-radius: 8px; max-width: 500px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
        out.println("h2 { color: #333; }");
        out.println(".form-group { margin: 15px 0; }");
        out.println("label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }");
        out.println("input[type='text'], input[type='password'] { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }");
        out.println("input[type='submit'] { background-color: #4CAF50; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("input[type='submit']:hover { background-color: #45a049; }");
        out.println(".result { background-color: #e7f3fe; border-left: 4px solid #2196F3; padding: 10px; margin-top: 20px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Login Servlet - GET Request Handler</h2>");
        
        // Display form
        out.println("<form method='GET' action='login'>");
        out.println("<div class='form-group'>");
        out.println("<label for='username'>Username:</label>");
        out.println("<input type='text' id='username' name='username' required>");
        out.println("</div>");
        out.println("<div class='form-group'>");
        out.println("<label for='password'>Password:</label>");
        out.println("<input type='password' id='password' name='password' required>");
        out.println("</div>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
        
        // Display submitted credentials if available
        if (username != null && !username.isEmpty()) {
            out.println("<div class='result'>");
            out.println("<h3>Submitted Credentials (GET):</h3>");
            out.println("<p><strong>Username:</strong> " + escapeHtml(username) + "</p>");
            out.println("<p><strong>Password:</strong> " + escapeHtml(password) + "</p>");
            out.println("</div>");
        }
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
    
    /**
     * Handles POST requests - processes form data securely
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // Get parameters from request
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Login Servlet - POST Request</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f4; }");
        out.println(".container { background-color: white; padding: 30px; border-radius: 8px; max-width: 500px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
        out.println("h2 { color: #333; }");
        out.println(".form-group { margin: 15px 0; }");
        out.println("label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }");
        out.println("input[type='text'], input[type='password'] { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }");
        out.println("input[type='submit'] { background-color: #2196F3; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("input[type='submit']:hover { background-color: #0b7dda; }");
        out.println(".result { background-color: #d4edda; border-left: 4px solid #28a745; padding: 10px; margin-top: 20px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Login Servlet - POST Request Handler</h2>");
        
        // Display form
        out.println("<form method='POST' action='login'>");
        out.println("<div class='form-group'>");
        out.println("<label for='username'>Username:</label>");
        out.println("<input type='text' id='username' name='username' required>");
        out.println("</div>");
        out.println("<div class='form-group'>");
        out.println("<label for='password'>Password:</label>");
        out.println("<input type='password' id='password' name='password' required>");
        out.println("</div>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
        
        // Display submitted credentials if available
        if (username != null && !username.isEmpty()) {
            out.println("<div class='result'>");
            out.println("<h3>✓ Credentials Received (POST - More Secure):</h3>");
            out.println("<p><strong>Username:</strong> " + escapeHtml(username) + "</p>");
            out.println("<p><strong>Password:</strong> " + escapeHtml(password) + "</p>");
            out.println("<p><em style='color: #666;'>Note: POST method is more secure than GET for sensitive data.</em></p>");
            out.println("</div>");
        }
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
    
    /**
     * Escapes HTML special characters to prevent XSS attacks
     */
    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
}

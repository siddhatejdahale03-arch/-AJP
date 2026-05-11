import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class MyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles HTTP GET requests
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        if (name == null) {
            name = "Guest";
        }

        try {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>My Servlet Application</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); margin: 0; padding: 0; min-height: 100vh; display: flex; justify-content: center; align-items: center; }");
            out.println("div { background-color: white; padding: 40px; border-radius: 10px; box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3); max-width: 500px; text-align: center; }");
            out.println("h1 { color: #667eea; margin: 0 0 20px 0; }");
            out.println("p { color: #555; font-size: 16px; line-height: 1.6; }");
            out.println("form { margin-top: 20px; display: flex; flex-direction: column; gap: 10px; }");
            out.println("input { padding: 10px; border: 2px solid #ddd; border-radius: 5px; font-size: 14px; }");
            out.println("button { padding: 10px 20px; background-color: #667eea; color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; font-weight: bold; transition: background-color 0.3s; }");
            out.println("button:hover { background-color: #764ba2; }");
            out.println(".info-box { background-color: #f0f0f0; padding: 15px; border-radius: 5px; margin-top: 20px; }");
            out.println(".timestamp { color: #999; font-size: 12px; margin-top: 15px; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div>");
            out.println("<h1>Welcome to MyServlet Application</h1>");
            out.println("<p>Hello, <strong>" + escapeHtml(name) + "</strong>! 👋</p>");
            
            out.println("<div class='info-box'>");
            out.println("<p><strong>Current Request Information:</strong></p>");
            out.println("<p>Request Method: " + request.getMethod() + "</p>");
            out.println("<p>Servlet Path: " + request.getServletPath() + "</p>");
            out.println("<p>Remote Address: " + request.getRemoteAddr() + "</p>");
            out.println("</div>");
            
            out.println("<form method='get' action='simple'>");
            out.println("<input type='text' name='name' placeholder='Enter your name' value='" + escapeHtml(name) + "' required>");
            out.println("<button type='submit'>Submit</button>");
            out.println("</form>");
            
            out.println("<form method='post' action='simple'>");
            out.println("<input type='hidden' name='name' value='" + escapeHtml(name) + "'>");
            out.println("<button type='submit'>POST Request</button>");
            out.println("</form>");
            
            out.println("<div class='timestamp'>");
            out.println("<p>Generated at: " + new java.util.Date() + "</p>");
            out.println("</div>");
            
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
    }

    /**
     * Handles HTTP POST requests
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        if (name == null) {
            name = "Guest";
        }

        try {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>POST Response - My Servlet</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%); margin: 0; padding: 0; min-height: 100vh; display: flex; justify-content: center; align-items: center; }");
            out.println("div { background-color: white; padding: 40px; border-radius: 10px; box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3); max-width: 500px; text-align: center; }");
            out.println("h1 { color: #f5576c; margin: 0 0 20px 0; }");
            out.println("p { color: #555; font-size: 16px; line-height: 1.6; }");
            out.println(".success-box { background-color: #e8f5e9; border-left: 4px solid #4caf50; padding: 15px; border-radius: 5px; margin: 20px 0; }");
            out.println("a { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #667eea; color: white; text-decoration: none; border-radius: 5px; }");
            out.println("a:hover { background-color: #764ba2; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div>");
            out.println("<h1>✓ POST Request Received</h1>");
            out.println("<div class='success-box'>");
            out.println("<p>Thank you, <strong>" + escapeHtml(name) + "</strong>!</p>");
            out.println("<p>Your POST request has been successfully processed.</p>");
            out.println("</div>");
            out.println("<p><strong>Request Details:</strong></p>");
            out.println("<p>Method: POST</p>");
            out.println("<p>Processing Time: " + System.currentTimeMillis() + " ms</p>");
            out.println("<a href='simple'>← Go Back</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
    }

    /**
     * Escapes HTML special characters for security
     */
    private String escapeHtml(String input) {
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#039;");
    }
}

package com.example.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Cookie;

/**
 * LoginServlet handles user authentication and state management
 * Demonstrates: HTTP Session, Cookies, and URL Rewriting
 */
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    // Demo credentials (in production, verify against database)
    private static final String DEMO_USERNAME = "admin";
    private static final String DEMO_PASSWORD = "password123";
    
    /**
     * GET: Display login form
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to login.jsp
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    /**
     * POST: Process login form submission
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String rememberMe = request.getParameter("remember");
        
        // Validate credentials
        if (username != null && password != null && 
            username.equals(DEMO_USERNAME) && password.equals(DEMO_PASSWORD)) {
            
            // 1. STATE MANAGEMENT: HTTP SESSION
            // Create/get session - server-side state management
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);
            session.setAttribute("loginTime", System.currentTimeMillis());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
            
            // 2. STATE MANAGEMENT: COOKIES
            // Store user preferences in cookies (client-side)
            if ("on".equals(rememberMe)) {
                Cookie usernameCookie = new Cookie("rememberedUsername", username);
                usernameCookie.setMaxAge(7 * 24 * 60 * 60); // 7 days
                usernameCookie.setPath("/");
                usernameCookie.setHttpOnly(true); // Prevent JavaScript access
                response.addCookie(usernameCookie);
                
                // Store preference flag
                Cookie rememberCookie = new Cookie("rememberMeEnabled", "true");
                rememberCookie.setMaxAge(7 * 24 * 60 * 60); // 7 days
                rememberCookie.setPath("/");
                response.addCookie(rememberCookie);
            }
            
            // 3. STATE MANAGEMENT: URL REWRITING (as fallback)
            // Redirect with session ID encoded in URL (fallback for disabled cookies)
            String redirectUrl = response.encodeRedirectURL(request.getContextPath() + "/dashboard");
            response.sendRedirect(redirectUrl);
            
        } else {
            // Login failed - redirect back with error
            String errorMsg = "Invalid username or password";
            String redirectUrl = request.getContextPath() + "/login.jsp?error=" + 
                                java.net.URLEncoder.encode(errorMsg, "UTF-8");
            response.sendRedirect(redirectUrl);
        }
    }
}

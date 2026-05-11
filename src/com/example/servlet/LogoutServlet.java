package com.example.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Cookie;

/**
 * LogoutServlet handles user logout and cleanup of state
 * Cleans up: HTTP Session, Cookies, and URL Rewriting
 */
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. CLEANUP: Invalidate HTTP Session
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        
        // 2. CLEANUP: Clear Cookies
        // Delete remember me cookies by setting maxAge to 0
        Cookie usernameCookie = new Cookie("rememberedUsername", "");
        usernameCookie.setMaxAge(0);
        usernameCookie.setPath("/");
        response.addCookie(usernameCookie);
        
        Cookie rememberCookie = new Cookie("rememberMeEnabled", "");
        rememberCookie.setMaxAge(0);
        rememberCookie.setPath("/");
        response.addCookie(rememberCookie);
        
        // Redirect to login page with success message
        response.sendRedirect(request.getContextPath() + "/logout.jsp");
    }
}

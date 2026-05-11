package com.example.servlet;

import java.io.IOException;
import java.util.Cookie;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * DashboardServlet demonstrates how to retrieve state information
 * from different sources (Session, Cookies, URL)
 */
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get session (doesn't create new one)
        HttpSession session = request.getSession(false);
        
        // Retrieve state from different sources
        String username = null;
        String sessionId = null;
        String loginTime = null;
        String rememberMe = "false";
        
        // 1. STATE FROM HTTP SESSION (Server-side)
        if (session != null) {
            username = (String) session.getAttribute("username");
            sessionId = session.getId();
            Long loginTimeMillis = (Long) session.getAttribute("loginTime");
            if (loginTimeMillis != null) {
                loginTime = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                    .format(new java.util.Date(loginTimeMillis));
            }
        }
        
        // 2. STATE FROM COOKIES (Client-side)
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("rememberMeEnabled".equals(cookie.getName())) {
                    rememberMe = cookie.getValue();
                }
            }
        }
        
        // 3. STATE FROM URL REWRITING (Fallback)
        String urlSessionId = request.getRequestedSessionId();
        
        // Check if user is logged in
        if (username == null || username.isEmpty()) {
            // User not logged in - redirect to login
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // Display dashboard with state information
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        String html = generateDashboardHTML(username, sessionId, loginTime, rememberMe, urlSessionId, 
                                           session != null ? session.getMaxInactiveInterval() : 0);
        response.getWriter().print(html);
    }
    
    private String generateDashboardHTML(String username, String sessionId, String loginTime, 
                                        String rememberMe, String urlSessionId, int maxInactiveInterval) {
        return """
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - State Management Demo</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }
        
        .container {
            max-width: 900px;
            margin: 0 auto;
        }
        
        .header {
            background: white;
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        
        .header h1 {
            color: #333;
            font-size: 28px;
        }
        
        .user-greeting {
            color: #667eea;
            font-size: 18px;
            font-weight: bold;
        }
        
        .btn-logout {
            background: #667eea;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
            font-weight: bold;
            text-decoration: none;
            transition: all 0.3s;
        }
        
        .btn-logout:hover {
            background: #5568d3;
            transform: translateY(-2px);
        }
        
        .card {
            background: white;
            border-radius: 10px;
            padding: 25px;
            margin-bottom: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }
        
        .card h2 {
            color: #667eea;
            margin-bottom: 15px;
            border-bottom: 2px solid #667eea;
            padding-bottom: 10px;
        }
        
        .info-table {
            width: 100%;
            border-collapse: collapse;
        }
        
        .info-table tr {
            border-bottom: 1px solid #eee;
        }
        
        .info-table td {
            padding: 12px;
            color: #555;
        }
        
        .info-table td:first-child {
            font-weight: bold;
            color: #333;
            width: 30%;
        }
        
        .code {
            background: #f5f5f5;
            padding: 10px;
            border-radius: 5px;
            font-family: monospace;
            word-break: break-all;
        }
        
        .status-active {
            color: #28a745;
            font-weight: bold;
        }
        
        .status-enabled {
            color: #28a745;
        }
        
        .status-disabled {
            color: #999;
        }
        
        .footer {
            text-align: center;
            color: white;
            margin-top: 30px;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>📊 Dashboard</h1>
            <div style="display: flex; align-items: center; gap: 20px;">
                <span class="user-greeting">Welcome, """ + username + """!</span>
                <a href="logout" class="btn-logout">Logout</a>
            </div>
        </div>
        
        <div class="card">
            <h2>1️⃣ HTTP Session (Server-Side State)</h2>
            <table class="info-table">
                <tr>
                    <td>Status:</td>
                    <td><span class="status-active">✓ Active</span></td>
                </tr>
                <tr>
                    <td>Session ID:</td>
                    <td><span class="code">""" + sessionId + """</span></td>
                </tr>
                <tr>
                    <td>Username:</td>
                    <td>""" + username + """</td>
                </tr>
                <tr>
                    <td>Login Time:</td>
                    <td>""" + loginTime + """</td>
                </tr>
                <tr>
                    <td>Max Idle Time:</td>
                    <td>""" + maxInactiveInterval + """ seconds (""" + (maxInactiveInterval / 60) + """ minutes)</td>
                </tr>
                <tr>
                    <td>Location:</td>
                    <td>Server Memory</td>
                </tr>
                <tr>
                    <td>Description:</td>
                    <td>Session data is stored on the server. Secure and persists during user's session. Session ID is typically sent to client via cookies.</td>
                </tr>
            </table>
        </div>
        
        <div class="card">
            <h2>🍪 Cookies (Client-Side State)</h2>
            <table class="info-table">
                <tr>
                    <td>Status:</td>
                    <td>""" + ("true".equals(rememberMe) ? "<span class='status-enabled'>✓ Enabled</span>" : "<span class='status-disabled'>✗ Disabled</span>") + """</td>
                </tr>
                <tr>
                    <td>Remember Me:</td>
                    <td>""" + ("true".equals(rememberMe) ? "Yes (checked at login)" : "No (not checked at login)") + """</td>
                </tr>
                <tr>
                    <td>Data Storage:</td>
                    <td>Client Browser</td>
                </tr>
                <tr>
                    <td>Expiration:</td>
                    <td>7 days (if enabled)</td>
                </tr>
                <tr>
                    <td>Description:</td>
                    <td>Cookies store small pieces of data on the client side. They are sent with every request. Use for user preferences and "Remember Me" functionality. HttpOnly flag prevents JavaScript access for security.</td>
                </tr>
            </table>
        </div>
        
        <div class="card">
            <h2>🔗 URL Rewriting (Fallback State)</h2>
            <table class="info-table">
                <tr>
                    <td>Status:</td>
                    <td>Fallback Mechanism</td>
                </tr>
                <tr>
                    <td>Method:</td>
                    <td><span class="code">response.encodeRedirectURL()</span></td>
                </tr>
                <tr>
                    <td>Current URL:</td>
                    <td>""" + (urlSessionId != null ? "<span class='code'>" + urlSessionId + "</span>" : "No URL session ID (cookies are working)") + """</td>
                </tr>
                <tr>
                    <td>Purpose:</td>
                    <td>Provides session tracking when cookies are disabled by the browser</td>
                </tr>
                <tr>
                    <td>Format:</td>
                    <td><span class="code">/path/;jsessionid=ID</span></td>
                </tr>
                <tr>
                    <td>Description:</td>
                    <td>URL rewriting embeds the session ID directly in URLs. Used when cookies are disabled. Less secure and less efficient than cookies, but provides a fallback mechanism.</td>
                </tr>
            </table>
        </div>
        
        <div class="card">
            <h2>📝 State Management Comparison</h2>
            <table class="info-table">
                <tr>
                    <td style="font-weight: bold;">Feature</td>
                    <td style="font-weight: bold;">HTTP Session</td>
                    <td style="font-weight: bold;">Cookies</td>
                    <td style="font-weight: bold;">URL Rewriting</td>
                </tr>
                <tr>
                    <td>Storage</td>
                    <td>Server</td>
                    <td>Client</td>
                    <td>URL</td>
                </tr>
                <tr>
                    <td>Security</td>
                    <td>High</td>
                    <td>Medium (if HttpOnly)</td>
                    <td>Low</td>
                </tr>
                <tr>
                    <td>Data Size</td>
                    <td>Unlimited</td>
                    <td>~4KB per cookie</td>
                    <td>URL length limited</td>
                </tr>
                <tr>
                    <td>Persistence</td>
                    <td>Session only</td>
                    <td>Configurable</td>
                    <td>Per request</td>
                </tr>
                <tr>
                    <td>Use Case</td>
                    <td>User auth, sensitive data</td>
                    <td>Preferences, tracking</td>
                    <td>Fallback mechanism</td>
                </tr>
            </table>
        </div>
        
        <div class="footer">
            <p>State Management Demo | Session expires after """ + (maxInactiveInterval / 60) + """ minutes of inactivity</p>
        </div>
    </div>
</body>
</html>
        """;
    }
}

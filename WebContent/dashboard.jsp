<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Get session (doesn't create new one)
    String username = (String) session.getAttribute("username");
    
    // If not logged in, redirect to login
    if (username == null || username.isEmpty()) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    
    // Retrieve state from different sources
    String sessionId = session.getId();
    Long loginTimeMillis = (Long) session.getAttribute("loginTime");
    String loginTime = "";
    if (loginTimeMillis != null) {
        loginTime = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
            .format(new java.util.Date(loginTimeMillis));
    }
    
    // Get cookies
    String rememberMe = "false";
    String rememberedUsername = "";
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie cookie : cookies) {
            if ("rememberMeEnabled".equals(cookie.getName())) {
                rememberMe = cookie.getValue();
            }
            if ("rememberedUsername".equals(cookie.getName())) {
                rememberedUsername = cookie.getValue();
            }
        }
    }
    
    // Get URL session ID (from URL rewriting)
    String urlSessionId = request.getRequestedSessionId();
    int maxInactiveInterval = session.getMaxInactiveInterval();
%>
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
            font-size: 13px;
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
                <span class="user-greeting">Welcome, <%= username %>!</span>
                <a href="logout.jsp" class="btn-logout">Logout</a>
            </div>
        </div>
        
        <!-- HTTP SESSION SECTION -->
        <div class="card">
            <h2>1️⃣ HTTP Session (Server-Side State)</h2>
            <table class="info-table">
                <tr>
                    <td>Status:</td>
                    <td><span class="status-active">✓ Active</span></td>
                </tr>
                <tr>
                    <td>Session ID:</td>
                    <td><span class="code"><%= sessionId %></span></td>
                </tr>
                <tr>
                    <td>Username:</td>
                    <td><strong><%= username %></strong></td>
                </tr>
                <tr>
                    <td>Login Time:</td>
                    <td><%= loginTime %></td>
                </tr>
                <tr>
                    <td>Max Idle Time:</td>
                    <td><%= maxInactiveInterval %> seconds (<%= (maxInactiveInterval / 60) %> minutes)</td>
                </tr>
                <tr>
                    <td>Storage Location:</td>
                    <td><strong>Server Memory</strong> (Secure)</td>
                </tr>
                <tr>
                    <td>How It Works:</td>
                    <td>Session object is created with <code>session.setAttribute()</code> and stored on the server. The browser receives session ID via cookie.</td>
                </tr>
            </table>
        </div>
        
        <!-- COOKIES SECTION -->
        <div class="card">
            <h2>🍪 Cookies (Client-Side State)</h2>
            <table class="info-table">
                <tr>
                    <td>Status:</td>
                    <td>
                        <% if ("true".equals(rememberMe)) { %>
                            <span class="status-enabled">✓ Enabled</span>
                        <% } else { %>
                            <span class="status-disabled">✗ Disabled (Not checked at login)</span>
                        <% } %>
                    </td>
                </tr>
                <% if ("true".equals(rememberMe)) { %>
                    <tr>
                        <td>Remembered Username:</td>
                        <td><span class="code"><%= rememberedUsername %></span></td>
                    </tr>
                <% } %>
                <tr>
                    <td>Remember Me Flag:</td>
                    <td><strong><%= "true".equals(rememberMe) ? "Yes" : "No" %></strong></td>
                </tr>
                <tr>
                    <td>Storage Location:</td>
                    <td><strong>Client Browser</strong> (User's computer)</td>
                </tr>
                <tr>
                    <td>Expiration:</td>
                    <td>7 days (if "Remember Me" was checked)</td>
                </tr>
                <tr>
                    <td>HttpOnly Flag:</td>
                    <td>✓ Enabled (prevents JavaScript access)</td>
                </tr>
                <tr>
                    <td>How It Works:</td>
                    <td>Cookies are created with <code>response.addCookie()</code> and sent to the browser. Browser stores them and sends them back with every request.</td>
                </tr>
            </table>
        </div>
        
        <!-- URL REWRITING SECTION -->
        <div class="card">
            <h2>🔗 URL Rewriting (Fallback Mechanism)</h2>
            <table class="info-table">
                <tr>
                    <td>Status:</td>
                    <td>Fallback Mechanism</td>
                </tr>
                <tr>
                    <td>Method:</td>
                    <td><code>response.encodeRedirectURL()</code></td>
                </tr>
                <tr>
                    <td>Current Status:</td>
                    <td>
                        <% if (urlSessionId != null && !urlSessionId.isEmpty()) { %>
                            <span class="code;jsessionid="><%= urlSessionId %></span> (Active)
                        <% } else { %>
                            No URL session ID (Cookies are working)
                        <% } %>
                    </td>
                </tr>
                <tr>
                    <td>Format:</td>
                    <td><span class="code">/path/;jsessionid=ABC123DEF456</span></td>
                </tr>
                <tr>
                    <td>When Used:</td>
                    <td>Fallback when cookies are disabled in the browser</td>
                </tr>
                <tr>
                    <td>Security Level:</td>
                    <td>⚠️ Lower (Session ID visible in URL and logs)</td>
                </tr>
                <tr>
                    <td>How It Works:</td>
                    <td>Session ID is embedded directly in the URL path. If cookies are disabled, browser will follow URLs with the session ID included.</td>
                </tr>
            </table>
        </div>
        
        <!-- COMPARISON TABLE -->
        <div class="card">
            <h2>📊 State Management Comparison</h2>
            <table class="info-table" style="font-size: 14px;">
                <tr style="background: #f0f4ff; font-weight: bold;">
                    <td>Feature</td>
                    <td style="text-align: center;">HTTP Session</td>
                    <td style="text-align: center;">Cookies</td>
                    <td style="text-align: center;">URL Rewriting</td>
                </tr>
                <tr>
                    <td>Storage</td>
                    <td>Server Memory</td>
                    <td>Client Browser</td>
                    <td>URL String</td>
                </tr>
                <tr>
                    <td>Security</td>
                    <td>🟢 High</td>
                    <td>🟡 Medium</td>
                    <td>🔴 Low</td>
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
                    <td>Configurable (days)</td>
                    <td>Single request</td>
                </tr>
                <tr>
                    <td>Performance</td>
                    <td>Server overhead</td>
                    <td>Sent every request</td>
                    <td>URL overhead</td>
                </tr>
                <tr>
                    <td>Requires Cookies</td>
                    <td>Yes (normally)</td>
                    <td>Yes</td>
                    <td>No</td>
                </tr>
                <tr>
                    <td>Best For</td>
                    <td>User auth, sensitive data</td>
                    <td>Preferences, tracking</td>
                    <td>Fallback mechanism</td>
                </tr>
            </table>
        </div>
        
        <!-- CODE EXAMPLE SECTION -->
        <div class="card">
            <h2>💻 Code Examples</h2>
            <table class="info-table">
                <tr>
                    <td>HTTP Session:</td>
                    <td>
                        <div class="code">
session.setAttribute("username", username);<br>
String user = (String) session.getAttribute("username");<br>
session.setMaxInactiveInterval(30 * 60);<br>
session.invalidate();
                        </div>
                    </td>
                </tr>
                <tr>
                    <td>Cookies:</td>
                    <td>
                        <div class="code">
Cookie cookie = new Cookie("name", "value");<br>
cookie.setMaxAge(7 * 24 * 60 * 60);<br>
cookie.setHttpOnly(true);<br>
response.addCookie(cookie);
                        </div>
                    </td>
                </tr>
                <tr>
                    <td>URL Rewriting:</td>
                    <td>
                        <div class="code">
String url = response.encodeRedirectURL("/path");<br>
response.sendRedirect(url);<br>
String sessionId = request.getRequestedSessionId();
                        </div>
                    </td>
                </tr>
            </table>
        </div>
        
        <div class="footer">
            <p>State Management Demo | Session expires after <%= (maxInactiveInterval / 60) %> minutes of inactivity</p>
            <p>All three state management techniques are working in this application!</p>
        </div>
    </div>
</body>
</html>

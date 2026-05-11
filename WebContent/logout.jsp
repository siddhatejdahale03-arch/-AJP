<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Logged Out - State Management Demo</title>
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
            display: flex;
            align-items: center;
            justify-content: center;
        }
        
        .container {
            background: white;
            border-radius: 10px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
            padding: 40px;
            max-width: 500px;
            width: 90%;
            text-align: center;
        }
        
        h1 {
            color: #28a745;
            margin-bottom: 10px;
            font-size: 32px;
        }
        
        p {
            color: #666;
            margin-bottom: 20px;
            line-height: 1.6;
        }
        
        .success-box {
            background: #d4edda;
            border: 1px solid #c3e6cb;
            color: #155724;
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 25px;
        }
        
        .info-box {
            background: #f0f4ff;
            border-left: 4px solid #667eea;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 5px;
            text-align: left;
        }
        
        .info-box h3 {
            color: #667eea;
            margin-bottom: 10px;
        }
        
        .info-box ul {
            list-style: none;
            padding-left: 20px;
        }
        
        .info-box li {
            color: #555;
            margin-bottom: 8px;
            position: relative;
        }
        
        .info-box li:before {
            content: "✓ ";
            color: #28a745;
            font-weight: bold;
            position: absolute;
            left: -20px;
        }
        
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 30px;
        }
        
        button, a {
            flex: 1;
            padding: 12px;
            font-size: 16px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-weight: bold;
            transition: all 0.3s;
            text-decoration: none;
            display: block;
        }
        
        .btn-login {
            background: #667eea;
            color: white;
        }
        
        .btn-login:hover {
            background: #5568d3;
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }
        
        .btn-home {
            background: #f0f4ff;
            color: #667eea;
            border: 2px solid #667eea;
        }
        
        .btn-home:hover {
            background: #667eea;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>👋 You've Been Logged Out</h1>
        
        <div class="success-box">
            <strong>Successfully logged out!</strong><br>
            All session data has been cleared.
        </div>
        
        <div class="info-box">
            <h3>State Cleanup Performed:</h3>
            <ul>
                <li><strong>HTTP Session:</strong> Invalidated on server</li>
                <li><strong>Cookies:</strong> Remember Me cookies deleted</li>
                <li><strong>URL Rewriting:</strong> Session ID no longer embedded in URLs</li>
            </ul>
        </div>
        
        <div class="info-box">
            <h3>What Happened:</h3>
            <p style="margin: 0;">
                When you logged out, the server invalidated your session, 
                removed your cookies, and cleared any URL-embedded session IDs. 
                Your browser no longer has any trace of your login session.
            </p>
        </div>
        
        <div class="button-group">
            <a href="login" class="btn-login">Login Again</a>
            <a href="index.jsp" class="btn-home">Back to Home</a>
        </div>
    </div>
</body>
</html>

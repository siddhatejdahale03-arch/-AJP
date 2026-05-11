<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>State Management Demo - Home</title>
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
        }
        
        h1 {
            color: #333;
            margin-bottom: 30px;
            text-align: center;
        }
        
        .info-box {
            background: #f0f4ff;
            border-left: 4px solid #667eea;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 5px;
        }
        
        .info-box h3 {
            color: #667eea;
            margin-bottom: 10px;
        }
        
        .info-box p {
            color: #555;
            line-height: 1.6;
            font-size: 14px;
        }
        
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 30px;
        }
        
        button {
            flex: 1;
            padding: 12px;
            font-size: 16px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-weight: bold;
            transition: all 0.3s;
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
        
        .btn-demo {
            background: #f0f4ff;
            color: #667eea;
            border: 2px solid #667eea;
        }
        
        .btn-demo:hover {
            background: #667eea;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>🔐 State Management Demo</h1>
        
        <div class="info-box">
            <h3>About This Application</h3>
            <p>This demo showcases three techniques for state management in web applications:</p>
        </div>
        
        <div class="info-box">
            <h3>1. Cookies</h3>
            <p>Stores user preferences on the client side. Persists even after browser closes. Used for "Remember Me" functionality.</p>
        </div>
        
        <div class="info-box">
            <h3>2. HTTP Session</h3>
            <p>Stores user data on the server side. Session data is secure and persists during the user's session (default: 30 minutes).</p>
        </div>
        
        <div class="info-box">
            <h3>3. URL Rewriting</h3>
            <p>Encodes session ID in URLs as a fallback when cookies are disabled. Visible in URL parameters.</p>
        </div>
        
        <div class="button-group">
            <button class="btn-login" onclick="window.location.href='login'">Login</button>
            <button class="btn-demo" onclick="window.location.href='dashboard'">Try Dashboard</button>
        </div>
    </div>
</body>
</html>

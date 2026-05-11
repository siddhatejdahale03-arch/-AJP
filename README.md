# State Management Demo - Login Form Application

A Java/JSP web application demonstrating three essential techniques for state management in web applications: **HTTP Sessions**, **Cookies**, and **URL Rewriting**.

## 📋 Project Structure

```
exp11/
├── WebContent/
│   ├── WEB-INF/
│   │   └── web.xml              # Servlet configuration
│   ├── index.jsp                # Home page
│   ├── login.jsp                # Login form
│   └── logout.jsp               # Logout confirmation
└── src/
    └── com/example/servlet/
        ├── LoginServlet.java    # Handles authentication & state setup
        ├── DashboardServlet.java # Displays state information
        └── LogoutServlet.java   # Cleans up state
```

## 🔐 State Management Techniques Demonstrated

### 1. HTTP Session (Server-Side State)
**File:** [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L37-L45)

```java
HttpSession session = request.getSession(true);
session.setAttribute("username", username);
session.setAttribute("loginTime", System.currentTimeMillis());
session.setMaxInactiveInterval(30 * 60); // 30 minutes
```

**Characteristics:**
- Stored on the **server** in memory
- Secure (data doesn't leave the server)
- Default timeout: 30 minutes of inactivity
- Session ID sent to client via cookie
- Best for sensitive user data

### 2. Cookies (Client-Side State)
**File:** [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L47-L58)

```java
Cookie usernameCookie = new Cookie("rememberedUsername", username);
usernameCookie.setMaxAge(7 * 24 * 60 * 60); // 7 days
usernameCookie.setPath("/");
usernameCookie.setHttpOnly(true); // Prevent JavaScript access
response.addCookie(usernameCookie);
```

**Characteristics:**
- Stored on the **client** browser
- Limited to ~4KB per cookie
- Persists across browser sessions (configurable)
- Sent with every HTTP request
- Use for preferences, "Remember Me", tracking
- HttpOnly flag prevents XSS attacks

### 3. URL Rewriting (Fallback Mechanism)
**File:** [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L60-L62)

```java
String redirectUrl = response.encodeRedirectURL(request.getContextPath() + "/dashboard");
response.sendRedirect(redirectUrl);
```

**Characteristics:**
- Session ID embedded in URL path: `path/;jsessionid=ID`
- Used when cookies are **disabled**
- Less secure (session ID visible in URL/logs)
- Limited by URL length constraints
- Automatic fallback in Java servlet containers

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or higher
- Apache Tomcat 8.5+ (or similar servlet container)
- Maven (optional, for building)

### Setup Steps

1. **Navigate to project directory:**
   ```bash
   cd /Users/varad/Desktop/exp11
   ```

2. **Compile Java files:**
   ```bash
   javac -d WebContent/WEB-INF/classes src/com/example/servlet/*.java
   ```
   (Create `classes` directory first if needed)

3. **Deploy to Tomcat:**
   - Copy entire `exp11` folder to `$TOMCAT_HOME/webapps/`
   - Or create a WAR file and deploy

4. **Start Tomcat:**
   ```bash
   $TOMCAT_HOME/bin/catalina.sh start
   ```

5. **Access the application:**
   - Home: `http://localhost:8080/exp11/`
   - Login: `http://localhost:8080/exp11/login`

## 📝 Demo Credentials

- **Username:** `admin`
- **Password:** `password123`

## 🔄 Application Flow

```
1. User visits home page (index.jsp)
   ↓
2. User clicks "Login" → navigates to login.jsp
   ↓
3. User enters credentials and submits form
   ↓
4. LoginServlet validates credentials:
   ✓ HTTP Session created (server-side)
   ✓ Cookies set if "Remember Me" checked (client-side)
   ✓ URL rewriting enabled (fallback)
   ↓
5. User redirected to dashboard
   ↓
6. DashboardServlet displays:
   - Session information
   - Cookie status
   - URL rewriting details
   ↓
7. User clicks "Logout"
   ↓
8. LogoutServlet cleans up:
   ✓ Session invalidated
   ✓ Cookies deleted
   ✓ URL session IDs cleared
   ↓
9. User redirected to logout confirmation
```

## 📊 State Information Displayed on Dashboard

The dashboard shows:

1. **HTTP Session Details:**
   - Session ID
   - Username from session
   - Login timestamp
   - Max idle time (30 minutes)

2. **Cookie Information:**
   - Whether "Remember Me" was checked
   - Cookie status (enabled/disabled)
   - Expiration time (7 days if enabled)

3. **URL Rewriting:**
   - Current session ID in URL (if cookies disabled)
   - Fallback status

4. **Comparison Table:**
   - Storage location
   - Security level
   - Data size limits
   - Persistence strategy
   - Use cases

## 🛡️ Security Features

1. **HttpOnly Cookies:** Prevents JavaScript access to cookies
2. **Session Invalidation:** Proper cleanup on logout
3. **Timeout:** Sessions automatically expire after 30 minutes
4. **Secure Defaults:** Sensitive data stored on server, not client

## 🔍 Key Code References

| Feature | File | Line |
|---------|------|------|
| Session creation | [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L37-L45) | 37-45 |
| Cookie creation | [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L47-L58) | 47-58 |
| URL rewriting | [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L60-L62) | 60-62 |
| Session retrieval | [DashboardServlet.java](src/com/example/servlet/DashboardServlet.java#L28-L30) | 28-30 |
| Cookie reading | [DashboardServlet.java](src/com/example/servlet/DashboardServlet.java#L42-L48) | 42-48 |
| Session cleanup | [LogoutServlet.java](src/com/example/servlet/LogoutServlet.java#L21-L23) | 21-23 |
| Cookie deletion | [LogoutServlet.java](src/com/example/servlet/LogoutServlet.java#L25-L34) | 25-34 |

## 📚 Learning Resources

- [HTTP Sessions (Oracle Docs)](https://docs.oracle.com/cd/E19226-01/820-7627/bncau/index.html)
- [Servlet Cookies](https://docs.oracle.com/javaee/7/api/javax/servlet/http/Cookie.html)
- [URL Rewriting Best Practices](https://owasp.org/www-community/attacks/URL_Redirects)

## 🔧 Customization

### Change Session Timeout
In [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L44):
```java
session.setMaxInactiveInterval(60 * 60); // 1 hour instead of 30 minutes
```

### Change Cookie Expiration
In [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L51):
```java
usernameCookie.setMaxAge(30 * 24 * 60 * 60); // 30 days instead of 7
```

### Add More Session Attributes
In [LoginServlet.java](src/com/example/servlet/LoginServlet.java#L38-L40):
```java
session.setAttribute("userId", getUserId());
session.setAttribute("email", getUserEmail());
```

## ❓ FAQ

**Q: Why use all three methods?**
A: Each serves different purposes - sessions for security, cookies for preferences, URL rewriting as a fallback.

**Q: Is URL rewriting still used?**
A: Rarely, since most browsers support cookies. It's a legacy fallback mechanism.

**Q: How can I test with cookies disabled?**
A: Use browser DevTools or test with `encodeURL()` instead of `encodeRedirectURL()`.

**Q: How secure are cookies?**
A: With `HttpOnly` and `Secure` flags, very secure. Without them, vulnerable to XSS.

## 📄 License

Educational demo - free to use and modify.

# MyServletApp - Simple Servlet Application

A basic Java servlet application demonstrating HTTP request handling and dynamic HTML generation.

## Directory Structure

```
MyServletApp/
├── src/
│   └── MyServlet.java           (Main servlet class)
├── WEB-INF/
│   ├── web.xml                  (Deployment descriptor)
│   ├── lib/                     (External JAR libraries - if needed)
│   └── classes/                 (Compiled servlet classes - auto-generated)
├── index.html                   (Landing page)
└── README.md                    (This file)
```

## Features

- **HTTP GET Handling**: Processes GET requests with optional parameters
- **HTTP POST Handling**: Demonstrates POST request processing
- **Dynamic HTML Generation**: Generates responsive HTML pages
- **Security**: Implements HTML escaping to prevent XSS attacks
- **Request Information Display**: Shows HTTP method, servlet path, remote address, etc.
- **Timestamp Display**: Displays when the page was generated

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Tomcat 9.0 or higher
- Basic understanding of servlets and web applications

## Setup and Deployment

### 1. Compile the Servlet

```bash
cd /Users/varad/Desktop/EXP8,9,10,11/MyServletApp
javac -cp "$CATALINA_HOME/lib/servlet-api.jar" src/MyServlet.java
```

### 2. Create Directory Structure for Tomcat

```bash
mkdir -p WEB-INF/classes
cp src/MyServlet.class WEB-INF/classes/
```

### 3. Create WAR File (Optional)

```bash
jar cvf MyServletApp.war WEB-INF/ index.html
```

### 4. Deploy to Tomcat

**Option A: Copy Application Directory**
```bash
cp -r /Users/varad/Desktop/EXP8,9,10,11/MyServletApp $CATALINA_HOME/webapps/
```

**Option B: Copy WAR File**
```bash
cp MyServletApp.war $CATALINA_HOME/webapps/
```

### 5. Start Tomcat

```bash
$CATALINA_HOME/bin/catalina.sh start
```

### 6. Access the Application

Open your browser and navigate to:
```
http://localhost:8080/MyServletApp/
```

Or directly access the servlet:
```
http://localhost:8080/MyServletApp/simple
```

## Usage

1. **Landing Page**: Visit `http://localhost:8080/MyServletApp/` to see the welcome page
2. **Servlet Access**: Click on "Access Servlet" or navigate to `/simple`
3. **GET Request**: Enter a name and click "Submit" to send a GET request
4. **POST Request**: Click "POST Request" to demonstrate POST handling
5. **Parameter Usage**: Visit `http://localhost:8080/MyServletApp/simple?name=YourName` to pass parameters

## File Descriptions

### MyServlet.java
- Main servlet class extending `HttpServlet`
- Implements `doGet()` method for handling GET requests
- Implements `doPost()` method for handling POST requests
- Includes HTML generation with inline CSS styling
- Implements security feature: HTML escaping method
- Displays request metadata

### web.xml
- Deployment descriptor for the servlet application
- Defines servlet class and URL mapping
- Maps `/simple` URL pattern to MyServlet
- Sets session timeout to 30 minutes
- Specifies welcome file as `index.html`

### index.html
- Static HTML landing page
- Provides navigation to the servlet
- Displays application information
- Uses gradient CSS styling

## Testing

### Test Scenarios:

1. **Basic Access**
   ```
   http://localhost:8080/MyServletApp/simple
   ```

2. **With Name Parameter (GET)**
   ```
   http://localhost:8080/MyServletApp/simple?name=John
   ```

3. **POST Request**
   - Fill the form and click "POST Request" button
   - Observe the different response page

4. **Security Test (XSS Prevention)**
   ```
   http://localhost:8080/MyServletApp/simple?name=<script>alert('test')</script>
   ```
   - Should display escaped HTML (not execute script)

## Stopping Tomcat

```bash
$CATALINA_HOME/bin/catalina.sh stop
```

## Troubleshooting

### Issue: Servlet returns 404
- **Solution**: Ensure WAR file is in `$CATALINA_HOME/webapps/` or check URL pattern in web.xml

### Issue: Cannot find servlet-api.jar
- **Solution**: Verify Tomcat installation and `$CATALINA_HOME` environment variable

### Issue: Class not found error
- **Solution**: Ensure compiled `.class` file is in `WEB-INF/classes/` directory

## Future Enhancements

- Add database connectivity
- Implement session management
- Add file upload capability
- Create REST API endpoints
- Add user authentication
- Implement logging

## Learning Objectives

This application demonstrates:
- How to create and deploy Java servlets
- HTTP GET and POST request handling
- Dynamic HTML generation from servlets
- Deployment descriptor configuration (web.xml)
- Security best practices (HTML escaping)
- Tomcat deployment process

## References

- [Apache Tomcat Documentation](https://tomcat.apache.org/tomcat-10.0-doc/)
- [Java Servlet API Documentation](https://javaee.github.io/servlet-spec/)
- [Jakarta EE Web Profile](https://jakarta.ee/specifications/webprofile/)

---

**Created for Educational Purposes**

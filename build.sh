// Quick build script for compilation
// Run with: javac -script build.sh or manually run the commands

#!/bin/bash

# Create output directories
mkdir -p WebContent/WEB-INF/classes

# Compile Java servlets
javac -d WebContent/WEB-INF/classes \
    -cp "$CATALINA_HOME/lib/servlet-api.jar:$CATALINA_HOME/lib/jsp-api.jar" \
    src/com/example/servlet/LoginServlet.java \
    src/com/example/servlet/DashboardServlet.java \
    src/com/example/servlet/LogoutServlet.java

echo "✓ Compilation complete!"
echo "✓ Next: Copy this folder to Tomcat webapps/ directory"
echo "✓ Command: cp -r exp11 \$TOMCAT_HOME/webapps/"

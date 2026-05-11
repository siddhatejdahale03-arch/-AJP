package com.calculator;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;
import java.nio.file.Paths;
import java.io.File;

public class CalculatorApp {
    public static void main(String[] args) {
        try {
            String baseDir = Paths.get(System.getProperty("user.dir"), "target", "tomcat").toAbsolutePath().toString();
            
            // Create base directory if it doesn't exist
            new File(baseDir).mkdirs();
            
            Tomcat tomcat = new Tomcat();
            tomcat.setPort(8080);
            tomcat.setBaseDir(baseDir);
            
            // Configure connector to accept external connections
            Connector connector = tomcat.getConnector();
            connector.setProperty("address", "0.0.0.0");

            // Create a new context
            String contextPath = "/calculator-app";
            String appBase = Paths.get(System.getProperty("user.dir"), "src", "main", "webapp").toAbsolutePath().toString();
            
            var ctx = tomcat.addWebapp(contextPath, appBase);

            // Add the servlet
            tomcat.addServlet(contextPath, "calculator", new CalculatorServlet());
            ctx.addServletMappingDecoded("/calculator", "calculator");

            printHeader();
            System.out.println("Starting Tomcat server on port 8080...");
            System.out.println("Listening on all interfaces (0.0.0.0)");
            System.out.println();
            
            tomcat.start();
            
            printSuccessHeader();
            System.out.println();
            System.out.println("📍 Access the calculator at:");
            System.out.println("   ➜ http://localhost:8080/calculator-app/calculator");
            System.out.println("   ➜ http://127.0.0.1:8080/calculator-app/calculator");
            System.out.println();
            System.out.println("Server is running and ready to accept requests!");
            System.out.println("Press Ctrl+C to stop the server");
            System.out.println();
            printFooter();
            System.out.println();
            
            tomcat.getServer().await();
            
        } catch (Exception e) {
            System.err.println("❌ ERROR: Failed to start server");
            System.err.println("Details: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
    
    private static void printHeader() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   SIMPLE CALCULATOR - SERVLET APP      ║");
        System.out.println("║      Running on External GUI           ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }
    
    private static void printSuccessHeader() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  ✓ Server Started Successfully!        ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    private static void printFooter() {
        System.out.println("════════════════════════════════════════");
    }
}

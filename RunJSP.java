import java.io.File;

public class RunJSP {
    public static void main(String[] args) throws Exception {
        System.out.println("To run this JSP file, you need a web server like Apache Tomcat.");
        System.out.println("\nAlternative: Use an online JSP runner or convert to a simpler format.");
        System.out.println("\nJSP file location: /Users/varad/Desktop/exp10/hello.jsp");
        System.out.println("\nTo set up Tomcat manually:");
        System.out.println("1. Download from: https://tomcat.apache.org/download-10.cgi");
        System.out.println("2. Extract it");
        System.out.println("3. Copy hello.jsp to: tomcat/webapps/ROOT/");
        System.out.println("4. Run: catalina.sh run");
        System.out.println("5. Visit: http://localhost:8080/hello.jsp");
    }
}

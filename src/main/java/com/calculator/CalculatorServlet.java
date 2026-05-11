package com.calculator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculator")
public class CalculatorServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Simple Calculator</title>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<style>");
        out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
        out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; justify-content: center; align-items: center; padding: 20px; }");
        out.println(".container { background: white; padding: 40px; border-radius: 15px; box-shadow: 0 15px 35px rgba(0,0,0,0.2); max-width: 500px; width: 100%; }");
        out.println("h1 { text-align: center; color: #333; margin-bottom: 10px; font-size: 32px; }");
        out.println(".subtitle { text-align: center; color: #888; margin-bottom: 30px; font-size: 14px; }");
        out.println(".form-group { margin-bottom: 20px; }");
        out.println("label { display: block; margin-bottom: 8px; color: #555; font-weight: 600; font-size: 14px; }");
        out.println("input[type='number'] { width: 100%; padding: 12px 15px; border: 2px solid #e0e0e0; border-radius: 8px; font-size: 16px; transition: border-color 0.3s; }");
        out.println("input[type='number']:focus { outline: none; border-color: #667eea; box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1); }");
        out.println("select { width: 100%; padding: 12px 15px; border: 2px solid #e0e0e0; border-radius: 8px; font-size: 16px; cursor: pointer; background-color: white; transition: border-color 0.3s; }");
        out.println("select:focus { outline: none; border-color: #667eea; box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1); }");
        out.println("button { width: 100%; padding: 14px 20px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; border: none; border-radius: 8px; font-size: 16px; font-weight: 600; cursor: pointer; transition: transform 0.2s, box-shadow 0.2s; margin-top: 10px; }");
        out.println("button:hover { transform: translateY(-2px); box-shadow: 0 10px 25px rgba(102, 126, 234, 0.3); }");
        out.println("button:active { transform: translateY(0); }");
        out.println(".result { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 25px; border-radius: 12px; margin-top: 30px; text-align: center; display: none; }");
        out.println(".result.show { display: block; animation: slideIn 0.3s ease-out; }");
        out.println("@keyframes slideIn { from { opacity: 0; transform: translateY(10px); } to { opacity: 1; transform: translateY(0); } }");
        out.println(".result-label { font-size: 14px; opacity: 0.9; margin-bottom: 10px; }");
        out.println(".result-value { font-size: 36px; font-weight: 700; }");
        out.println(".result-expression { font-size: 16px; margin-top: 15px; opacity: 0.85; }");
        out.println(".error { background: #fee; color: #c33; padding: 15px; border-radius: 8px; margin-top: 20px; border-left: 4px solid #c33; display: none; }");
        out.println(".error.show { display: block; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>🧮 Calculator</h1>");
        out.println("<p class='subtitle'>Simple Web-Based Calculator</p>");
        out.println("<form id='calculatorForm' method='POST' action='calculator'>");
        
        out.println("<div class='form-group'>");
        out.println("<label for='num1'>First Number</label>");
        out.println("<input type='number' id='num1' name='num1' step='0.01' placeholder='Enter first number' required>");
        out.println("</div>");
        
        out.println("<div class='form-group'>");
        out.println("<label for='num2'>Second Number</label>");
        out.println("<input type='number' id='num2' name='num2' step='0.01' placeholder='Enter second number' required>");
        out.println("</div>");
        
        out.println("<div class='form-group'>");
        out.println("<label for='operation'>Operation</label>");
        out.println("<select id='operation' name='operation' required>");
        out.println("<option value=''>-- Select Operation --</option>");
        out.println("<option value='add'>Addition (+)</option>");
        out.println("<option value='subtract'>Subtraction (-)</option>");
        out.println("<option value='multiply'>Multiplication (×)</option>");
        out.println("<option value='divide'>Division (÷)</option>");
        out.println("<option value='modulus'>Modulus (%)</option>");
        out.println("</select>");
        out.println("</div>");
        
        out.println("<button type='submit'>Calculate</button>");
        out.println("<div class='error' id='error'></div>");
        out.println("<div class='result' id='result'>");
        out.println("<div class='result-label'>RESULT</div>");
        out.println("<div class='result-value' id='resultValue'>0</div>");
        out.println("<div class='result-expression' id='resultExpression'></div>");
        out.println("</div>");
        
        out.println("</form>");
        out.println("</div>");
        
        out.println("<script>");
        out.println("document.getElementById('calculatorForm').addEventListener('submit', function(e) {");
        out.println("    e.preventDefault();");
        out.println("    const num1 = parseFloat(document.getElementById('num1').value);");
        out.println("    const num2 = parseFloat(document.getElementById('num2').value);");
        out.println("    const operation = document.getElementById('operation').value;");
        out.println("    const errorDiv = document.getElementById('error');");
        out.println("    const resultDiv = document.getElementById('result');");
        out.println("    errorDiv.classList.remove('show');");
        out.println("    resultDiv.classList.remove('show');");
        out.println("    ");
        out.println("    if (!operation) {");
        out.println("        errorDiv.textContent = 'Please select an operation';");
        out.println("        errorDiv.classList.add('show');");
        out.println("        return;");
        out.println("    }");
        out.println("    ");
        out.println("    let result, operationSymbol, operationName;");
        out.println("    ");
        out.println("    switch(operation) {");
        out.println("        case 'add':");
        out.println("            result = num1 + num2;");
        out.println("            operationSymbol = '+';");
        out.println("            operationName = 'Addition';");
        out.println("            break;");
        out.println("        case 'subtract':");
        out.println("            result = num1 - num2;");
        out.println("            operationSymbol = '-';");
        out.println("            operationName = 'Subtraction';");
        out.println("            break;");
        out.println("        case 'multiply':");
        out.println("            result = num1 * num2;");
        out.println("            operationSymbol = '×';");
        out.println("            operationName = 'Multiplication';");
        out.println("            break;");
        out.println("        case 'divide':");
        out.println("            if (num2 === 0) {");
        out.println("                errorDiv.textContent = '❌ Error: Cannot divide by zero!';");
        out.println("                errorDiv.classList.add('show');");
        out.println("                return;");
        out.println("            }");
        out.println("            result = num1 / num2;");
        out.println("            operationSymbol = '÷';");
        out.println("            operationName = 'Division';");
        out.println("            break;");
        out.println("        case 'modulus':");
        out.println("            if (num2 === 0) {");
        out.println("                errorDiv.textContent = '❌ Error: Cannot perform modulus with zero!';");
        out.println("                errorDiv.classList.add('show');");
        out.println("                return;");
        out.println("            }");
        out.println("            result = num1 % num2;");
        out.println("            operationSymbol = '%';");
        out.println("            operationName = 'Modulus';");
        out.println("            break;");
        out.println("    }");
        out.println("    ");
        out.println("    document.getElementById('resultValue').textContent = result % 1 === 0 ? result : result.toFixed(4);");
        out.println("    document.getElementById('resultExpression').textContent = num1 + ' ' + operationSymbol + ' ' + num2 + ' = ' + (result % 1 === 0 ? result : result.toFixed(4));");
        out.println("    resultDiv.classList.add('show');");
        out.println("});");
        out.println("</script>");
        
        out.println("</body>");
        out.println("</html>");
        out.close();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // POST requests will be handled by client-side JavaScript
        // Redirect back to GET to display form
        response.sendRedirect("calculator");
    }
} 
package com.calculator;

import java.util.Scanner;

public class SimpleCalculator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        displayHeader();
        
        boolean continueCalculation = true;
        
        while (continueCalculation) {
            try {
                System.out.println("\n" + "=".repeat(50));
                System.out.println("ENTER YOUR NUMBERS AND OPERATION");
                System.out.println("=".repeat(50) + "\n");
                
                // Get first number
                System.out.print("Enter first number: ");
                double num1 = getValidNumber(scanner);
                
                // Get second number
                System.out.print("Enter second number: ");
                double num2 = getValidNumber(scanner);
                
                // Get operation
                System.out.println("\nSelect operation:");
                System.out.println("  1. Addition (+)");
                System.out.println("  2. Subtraction (-)");
                System.out.println("  3. Multiplication (*)");
                System.out.println("  4. Division (/)");
                System.out.println("  5. Modulus (%)");
                System.out.print("\nEnter your choice (1-5): ");
                
                int choice = getValidChoice(scanner);
                
                double result = performCalculation(num1, num2, choice);
                
                displayResult(num1, num2, choice, result);
                
                // Ask if user wants to continue
                System.out.print("\nDo you want to perform another calculation? (yes/no): ");
                String response = scanner.nextLine().trim().toLowerCase();
                continueCalculation = response.equals("yes") || response.equals("y");
                
            } catch (Exception e) {
                System.err.println("\n❌ ERROR: " + e.getMessage());
                System.out.println("Please try again with valid inputs.\n");
                scanner.nextLine(); // Clear buffer
            }
        }
        
        displayGoodbye();
        scanner.close();
    }
    
    private static void displayHeader() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     SIMPLE CALCULATOR APPLICATION      ║");
        System.out.println("║          Running Standalone            ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    private static void displayGoodbye() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  Thank you for using Calculator!       ║");
        System.out.println("║  Goodbye! Have a great day!            ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\n");
    }
    
    private static double getValidNumber(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.print("Input cannot be empty. Please enter a number: ");
                    continue;
                }
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a valid number: ");
            }
        }
    }
    
    private static int getValidChoice(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 5) {
                    return choice;
                } else {
                    System.out.print("Invalid choice! Please enter a number between 1 and 5: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number between 1 and 5: ");
            }
        }
    }
    
    private static double performCalculation(double num1, double num2, int operation) {
        switch (operation) {
            case 1:
                return num1 + num2;
            case 2:
                return num1 - num2;
            case 3:
                return num1 * num2;
            case 4:
                if (num2 == 0) {
                    throw new ArithmeticException("Cannot divide by zero!");
                }
                return num1 / num2;
            case 5:
                if (num2 == 0) {
                    throw new ArithmeticException("Cannot perform modulus with zero!");
                }
                return num1 % num2;
            default:
                throw new IllegalArgumentException("Invalid operation!");
        }
    }
    
    private static void displayResult(double num1, double num2, int operation, double result) {
        String operationName = "";
        String operationSymbol = "";
        
        switch (operation) {
            case 1:
                operationName = "ADDITION";
                operationSymbol = "+";
                break;
            case 2:
                operationName = "SUBTRACTION";
                operationSymbol = "-";
                break;
            case 3:
                operationName = "MULTIPLICATION";
                operationSymbol = "*";
                break;
            case 4:
                operationName = "DIVISION";
                operationSymbol = "/";
                break;
            case 5:
                operationName = "MODULUS";
                operationSymbol = "%";
                break;
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("CALCULATION RESULT");
        System.out.println("=".repeat(50));
        System.out.println("\nOperation: " + operationName);
        System.out.println("Expression: " + num1 + " " + operationSymbol + " " + num2);
        System.out.println("\n✓ RESULT: " + formatResult(result));
        System.out.println("\n" + "=".repeat(50));
    }
    
    private static String formatResult(double result) {
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.format("%.4f", result);
        }
    }
}

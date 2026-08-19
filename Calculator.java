import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> history = new ArrayList<>();
        
        printHeader();
        
        double currentResult = 0;
        boolean isFirstCalculation = true;
        
        while (true) {
            double num1 = 0;
            
            if (isFirstCalculation) {
                num1 = getValidNumber(scanner, " [?] Enter the first number: ");
            } else {
                num1 = currentResult;
                System.out.println(" [+] Current Value in Memory: { " + num1 + " }");
            }
            
            System.out.print(" [?] Enter an operator (+, -, *, /) or 'exit': ");
            String opInput = scanner.next();
            
            if (opInput.equalsIgnoreCase("exit")) {
                break;
            }
            
            char operator = opInput.charAt(0);
            
            if (operator != '+' && operator != '-' && operator != '*' && operator != '/') {
                System.out.println("\n [!] ERROR: Invalid operator! Let's try that again.\n");
                continue;
            }
            
            double num2 = getValidNumber(scanner, " [?] Enter the next number: ");
            
            boolean validOperation = true;
            double result = 0;
            
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        System.out.println("\n [!] ERROR: You can't divide by zero!\n");
                        validOperation = false;
                    }
                    break;
            }
            
            if (validOperation) {
                String historyEntry = num1 + " " + operator + " " + num2 + " = " + result;
                history.add(historyEntry);
                currentResult = result;
                isFirstCalculation = false;
                
                // Creative Result Box
                System.out.println("\n  +-----------------------------------------------+");
                System.out.printf("  |  RESULT: %-36s |%n", result);
                System.out.println("  +-----------------------------------------------+\n");
            }
        }
        
        printReceipt(history);
        scanner.close();
    }
    
    // Helper method with clear error formatting
    private static double getValidNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("\n [!] OOPS! That doesn't look like a valid number. Try again.\n");
                scanner.next(); 
            }
        }
    }

    // Creative Header Art
    private static void printHeader() {
        System.out.println("\n");
        System.out.println("   ================================================= ");
        System.out.println("  ||                                               ||");
        System.out.println("  ||             ADVANCED JAVA CALCULATOR          ||");
        System.out.println("  ||                      v2.0                     ||");
        System.out.println("  ||                                               ||");
        System.out.println("  ||     [ Type 'exit' at any prompt to close ]    ||");
        System.out.println("   ================================================= \n");
    }

    // Creative Receipt Output
    private static void printReceipt(List<String> history) {
        System.out.println("\n");
        System.out.println("  =================================================");
        System.out.println("                     SESSION RECEIPT               ");
        System.out.println("  =================================================");
        
        if (history.isEmpty()) {
            System.out.println("     No calculations were made.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.printf("     %d)  %s%n", (i + 1), history.get(i));
            }
        }
        System.out.println("  =================================================");
        System.out.println("              Thank you for using Calc!            ");
        System.out.println("  =================================================\n");
    }
}

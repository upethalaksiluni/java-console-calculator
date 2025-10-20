import java.util.Scanner;

public class Calculator {
    
    // Method for addition
    public static double add(double num1, double num2) {
        return num1 + num2;
    }
    
    // Method for subtraction
    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }
    
    // Method for multiplication
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }
    
    // Method for division with divide-by-zero handling
    public static double divide(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return 0;
        }
        return num1 / num2;
    }
    
    // Display menu options
    public static void displayMenu() {
        System.out.println("\n========== CALCULATOR MENU ==========");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
        System.out.println("====================================");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculation = true;
        
        System.out.println("Welcome to Java Console Calculator!");
        
        // Loop to allow multiple calculations
        while (continueCalculation) {
            displayMenu();
            System.out.print("Enter your choice (1-5): ");
            
            int choice = scanner.nextInt();
            
            if (choice == 5) {
                System.out.println("Thank you for using Calculator. Goodbye!");
                continueCalculation = false;
                break;
            }
            
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Please enter a number between 1 and 5.");
                continue;
            }
            
            // Get two numbers from user
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();
            
            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();
            
            double result = 0;
            boolean validOperation = true;
            
            // Perform calculation based on choice
            switch (choice) {
                case 1:
                    result = add(num1, num2);
                    System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
                    break;
                case 2:
                    result = subtract(num1, num2);
                    System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                    break;
                case 3:
                    result = multiply(num1, num2);
                    System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                    break;
                case 4:
                    if (num2 == 0) {
                        validOperation = false;
                    } else {
                        result = divide(num1, num2);
                        System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                    }
                    break;
            }
        }
        
        scanner.close();
    }
}
package ie.atu;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner scan1 = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = scan1.nextDouble();
        System.out.println("You entered: "+num1);
        System.out.println(" Enter second the second number: ");
        Scanner scan2 = new Scanner(System.in);
        double num2 = scan2.nextDouble();
        System.out.println("You entered: "+num2);
        String operation;
        System.out.println("Enter operation: (add, subtract, multiply, divide): ");
        Scanner operation1 = new Scanner(System.in);
        operation = operation1.nextLine();


        double result = switch (operation){
             case "add" ->{
                 yield num1 + num2;
             }
             case "subtract" ->{
                 yield num1 - num2;
             }
             case "multiple"->{
                 yield num1 * num2;
             }
             case "divide"->{
                 if(num2==0){
                     System.out.println("Can not divide by zero");
                 }
                 yield num1 / num2;
             }
             default ->{
                 System.out.println("Invalid operation");
                 yield 0;
             }
         };
         System.out.println("result "+result);

    }
}

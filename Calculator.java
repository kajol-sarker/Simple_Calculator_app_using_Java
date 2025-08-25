import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);    // Create a Scanner object to read input
    
        System.out.print("Enter First Number: ");
        double num1 = input.nextDouble();

        System.out.print("Operation");
        char operator = input.next().charAt(0);

        System.out.print("Enter Second Number: ");
        double num2 = input.nextDouble();
    
        double result = 0;

        if (operator == '+'){
            result = num1 + num2;
        } 
        else if (operator == '-'){
            result = num1 - num2;
        }  
        else if (operator == '*'){
            result = num1 * num2;
        }
        else if (operator == '/') {
            if (num2!=0) {
                result = num1 / num2;
            }
            else {
                System.out.println("Not divided by zero.");
                input.close();
                return;
            } 
        }
        else {
            System.out.println("Invalid operator.");
            input.close();
            return;
        }
        System.out.println("The result is: "+ result);
        input.close();
    }
}
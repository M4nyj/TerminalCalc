package dev.m4nyj.calc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TerminalCalc {
    public static void main(String[] agrs){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input;
        char operator;
        double operand1, operand2, result = 0;
        try {
            operand1 = getOperator(br, "Input the number: ");

            do {
                System.out.print("Enter operator (+ - * / ^ %): ");
                operator = br.readLine().charAt(0);

                if (!isOperator(operator)){
                    System.out.println("Invalid Operator, please try again");
                }
            } while (!isOperator(operator));

            operand2 = getOperator(br, "Input the second number: ");

            try {
                switch (operator) {
                    case '+': result = operand1 + operand2; break;
                    case '-': result = operand1 - operand2; break;
                    case '*': result = operand1 * operand2; break;
                    case '/': result = operand1 / operand2; break;
                    case '^': result = Math.pow(operand1, operand2); break;
                    case '%': result = operand1 % operand2; break;
                    default: System.out.println("Cannot find operation"); break;
                }
            }
            catch (ArithmeticException e){
                System.out.println("attempt to divide by zero");
                return;
            }

            System.out.println(operand1 + " " + Character.toString(operator) + " " + operand2 + " = " + result);
        }
        catch(IOException e){
            System.out.println("IO Error happened: " + e);
        }
    }

    private static double getOperator(BufferedReader br, String inputTitle){
        String input;
        Double res = null;
        do {
            System.out.print(inputTitle);
            try {
                input = br.readLine();
                res = Double.parseDouble(input);
            }
            catch (NumberFormatException e){
                System.out.println("Invalid Number Format, please try again");
            }
            catch (IOException e){
                System.out.println("IO Error happened: " + e);
            }
        } while (res == null);
        return res;
    }

    private static boolean isOperator(char s){
        return s == '+' ||
                s == '-' ||
                s == '*' ||
                s == '/' ||
                s == '^' ||
                s == '%';
    }
}

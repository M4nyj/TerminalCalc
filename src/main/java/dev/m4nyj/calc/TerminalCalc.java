package dev.m4nyj.calc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TerminalCalc {
    public static void main(String[] args){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String opInput;
        char operator = 0;
        double operand1, operand2, result = 0;
        try {
            operand1 = readOperand(br, "Input the number: ");

            do {
                System.out.print("Enter operator (+ - * / ^ %): ");
                opInput = br.readLine();

                if (opInput == null || opInput.trim().length() != 1 || !isOperator(opInput.trim().charAt(0))){
                    System.out.println("Invalid Operator, please try again");
                }
                else{
                    operator = opInput.trim().charAt(0);
                }
            } while (!isOperator(operator));

            operand2 = readOperand(br, "Input the second number: ");

            switch (operator) {
                case '+': result = operand1 + operand2; break;
                case '-': result = operand1 - operand2; break;
                case '*': result = operand1 * operand2; break;
                case '/': result = operand1 / operand2; break;
                case '^': result = Math.pow(operand1, operand2); break;
                case '%': result = operand1 % operand2; break;
                default: System.out.println("Cannot find operation"); break;
            }

            System.out.println(operand1 + " " + Character.toString(operator) + " " + operand2 + " = " + result);
        }
        catch(IOException e){
            System.out.println("IO Error happened: " + e);
        }
    }

    private static double readOperand(BufferedReader br, String inputTitle) throws IOException{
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

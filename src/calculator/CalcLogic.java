/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculator;
import java.util.Scanner;

public class CalcLogic {
    Scanner input = new Scanner(System.in);
    int operation;
    double num1,num2,result;
    byte reuse;
    public void menu() {
        System.out.println("Choose an operation: ");
        System.out.println("1-Add");
        System.out.println("2-Substract");
        System.out.println("3-Multiply");
        System.out.println("4-Divide");
        System.out.println("5-Modulus");
        System.out.println("0-Exit");
        System.out.print("Shoose an operation: ");
        operation = input.nextInt();
        if (operation == 0) {
            System.out.println("Thanks for using our app");
        }
        do {
            if (operation == 0 || operation == 1 || operation == 2 || operation == 3 || operation == 4 || operation == 5) {
                break;
            }
            System.out.print("Please enter a valid number: ");
            operation = input.nextInt();
        } while (operation != 0 && operation != 1 && operation != 2 && operation != 3 && operation != 4 && operation != 5);
    }
    public void calculations(double num1,double num2) {
        switch (operation) {
                case 1:
                    result = num1 + num2;
                    System.out.println("= "+result);
                    break;
                case 2:
                    result = num1 - num2;
                    System.out.println("= "+result);
                    break;
                case 3:
                    result = num1 * num2;
                    System.out.println("= "+result);
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Can't divide by 0");
                        System.out.println("Please reenter the numbers");
                        start();
                    } else {
                        result = num1 / num2;
                        System.out.println("= "+result);
                    }
                    break;
                case 5:
                    result = num1 % num2;
                    System.out.println("= "+result);
                    break;
                default:
                    System.out.println("F");
                    break;
        }
    }
    public void start() {
        System.out.print("Enter first number: ");
        num1 = input.nextDouble();
        System.out.print("Enter second number: ");
        num2 = input.nextDouble();
        calculations(num1,num2);
    }
    public void repeat() {
        do {
            System.out.println("Do you want to continue?");
            System.out.print("1- Yes \t 2- No : ");
            reuse =input.nextByte();
            if (reuse==2) {
                break;
            }
            menu();
            if (operation !=0) {
                start();
            } else if (operation == 0) {
                break;
            }
        } while(reuse == 1);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator;

public class Calculator {
    
    public static void main(String[] args) {
        CalcLogic calc = new CalcLogic();
        System.out.println("Welcome to our Calculator app");
        System.out.println("------------------------------");
        calc.menu();
        if(calc.operation !=0) {
            calc.start();
            calc.repeat();
        }
    }
    
}

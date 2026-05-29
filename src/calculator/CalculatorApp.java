/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculator;
import java.util.Scanner;
/**
 *
 * @author dylanhersee
 */
public class CalculatorApp {
    public static void main (String[] args){
        int num1 = 0;
        int num2= 0;
        String input = "";
        int sum = 0;
        String method;
        
         Scanner s = new Scanner(System.in);
        System.out.println("Enter the first number");
        num1 = s.nextInt();
        
        System.out.println("Would you like to +, -, *, %");
        input = s.next();
        
        System.out.println("Enter second number");
        num2 = s.nextInt();
        
         //declare Objects
        Calculator c = new Calculator();
        c.setNum1(num1);
        c.setNum2(num2);
        c.setInput(input);
        c.setSum(sum);
        sum = c.getSum();
      
        System.out.println("Answer: " + sum);
    
    }
    
}

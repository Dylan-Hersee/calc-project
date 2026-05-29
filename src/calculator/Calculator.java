/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator;

/**
 *
 * @author dylanhersee
 */
public class Calculator {
    private int num1;
    private int num2;
    private int sum;
    private String input;
    
    //Constructors
    
    public Calculator(){
    num1 = 0;
    num2 = 0;
    sum = 0;
    input = "";
    }
    
    public void setNum1(int num1){
    this.num1 = num1;
    }
    
    public void setNum2(int num2){
    this.num2 = num2;
    }
    
    
    public void setInput(String input){
    this.input = input;
    }
    
    public void setSum(int sum){
    this.sum = sum;
    }
          
    public int getSum(){
        String[] method = {"+", "-", "%", "*"};
        
        if(input.equals(method[0])){
        sum = num1 + num2;    
        }
        
        else if(input.equals(method[1])){
            sum = num1 - num2;
        }
        
        else if(input.equals(method[2])){
        sum = num1 / num2;
        }
        
        else {
         sum = num1 * num2;   
        }   
        
        return sum;
    }
    
    
}

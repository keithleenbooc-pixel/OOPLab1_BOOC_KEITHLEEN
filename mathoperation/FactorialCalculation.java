/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class FactorialCalculation extends NumberAnalysis{
    public FactorialCalculation(int number){
        super(number);
    }
    
    @Override
    public void calculate(){
        int n = getNumber();
        
        if (n < 0){
            System.out.println("Invalid: cannot calculate the factorial of negative numbers.");
            setResult(0.0);
            return;
        }
        
        double Factorial = 1;
        for (int i =1; i <= n; i++){
            Factorial = Factorial * i;
        }
        
        setResult(Factorial);
    }
}

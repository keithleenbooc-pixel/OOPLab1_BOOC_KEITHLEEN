/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class PrimeChecker extends NumberAnalysis{
    public PrimeChecker(int number){
        super(number);
    }
    
    @Override
    public void calculate(){
        int n = getNumber();
        boolean Prime = true;
        
        if (n <= 1){
            Prime = false;
        }
        else {
            for (int i = 2; i <= Math.sqrt(n); i++){
                if (n % i == 0){
                    Prime = false;
                    break;
                }
            }
        }
        
        if (Prime){
            setResult(1.0);
        }
        else {
            setResult(0.0);
        }
    }
}
    
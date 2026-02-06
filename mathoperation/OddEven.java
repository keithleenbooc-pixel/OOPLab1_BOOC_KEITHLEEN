/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class OddEven extends NumberAnalysis{
    public OddEven (int number){
        super(number);
    }
    
    @Override
    public void calculate(){
        int n = getNumber();
        if (n % 2 == 0){
            setResult(1.0);
        }
        else {
            setResult(0.0);
        }
    }
    
}

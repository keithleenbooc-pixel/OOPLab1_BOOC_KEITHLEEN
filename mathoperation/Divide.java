/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class Divide extends Arithmetic{
    public Divide (double value1, double value2){
        super(value1, value2);
    }
    
    @Override
    public void calculate(){
        if (getValue2()==0){
            System.out.println("Warning : Undefined!!");
        }
        else {
            double Quotient = getValue1() / getValue2();
            setResult(Quotient);
        }
    }
    
}

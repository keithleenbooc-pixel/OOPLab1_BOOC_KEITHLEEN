/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class Adding extends Arithmetic{
    public Adding (double value1, double value2){
        super(value1, value2);
    }    
    @Override   
    public void calculate(){
        double Add = getValue1() + getValue2();
        setResult(Add);
    }
}

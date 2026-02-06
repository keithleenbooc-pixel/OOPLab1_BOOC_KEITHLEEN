/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class Geometry extends MathMainOperation{
    
    public boolean valid(double dimension){
        if (dimension < 0){
            System.out.println("Invalid! : Dimension value cannot be negative!");
            return false;
        }
        return true;
    }
}

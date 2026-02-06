/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class Rectangle extends Geometry{
    private double width;
    private double length;
    
    public Rectangle(double length, double width){
        setDimension(length , width);
    }
    
    public void setDimension(double length, double width){
        if (valid(length) && valid(width)){
            this.length = length;
            this.width = width;
        }
        else {
            this.length = 0;
            this.width = 0;
        }
    }
    public void calculateA(){
        double Area = length * width;
        setResult(Area);
    }
    
    public void calculatePmeter(){
        double P = 2 * length + 2 * width;
        setResult(P);
    }
}

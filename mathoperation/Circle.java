/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class Circle extends Geometry{
    private double Radius;
    
    public Circle(double Radius){
        setRadius(Radius);
    }
    
    public void setRadius(double Radius){
        if (valid(Radius)){
            this.Radius = Radius;
        }
        else {
            this.Radius = 0;
        }
    }
    
    @Override
    public void calculate(){
        double Area = Math.PI * Math.pow(Radius, 2);
        setResult(Area);
    }
    
    public void calculatorPerimeter(){
        double Perimeter = 2 * Math.PI * Radius;
        setResult(Perimeter);
    }
}

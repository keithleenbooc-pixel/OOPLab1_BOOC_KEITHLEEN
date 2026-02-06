/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mathoperation;

/**
 *
 * @author elize
 */
public class MainApp {
    
    public static void main(String[] args) {
        //PROBLEM 1: Arithmetic
        MathMainOperation A = new Adding(9, 8);
        MathMainOperation S = new Minus(6, 1);
        MathMainOperation M = new Multiply(8, 9);
        MathMainOperation D = new Divide(10, 6);
        
        A.calculate();
        S.calculate();
        M.calculate();
        D.calculate();
        
        System.out.println("Addition Answer: " + A.getResult());
        System.out.println("Subtraction Answer: " + S.getResult());
        System.out.println("Multiplication Answer: " + M.getResult());
        System.out.println("Division Answer: " + D.getResult());
        
        System.out.println("");
        System.out.println("");
        
        //PROBLEM 2: Geometry
        MathMainOperation C = new Circle(9);
        MathMainOperation R = new Rectangle(7, 3);
        Circle X = new Circle (7);
        Rectangle Y = new Rectangle(9, 5);
        
        C.calculate();
        R.calculate();
        X.calculatorPerimeter();
        Y.calculatePmeter();
        
        System.out.println("Area = " + C.getResult());
        System.out.println("Area = " + R.getResult());
        System.out.println("Circumference: " + X.getResult());
        System.out.println("Perimeter: " + Y.getResult());
        
        System.out.println("");
        System.out.println("");
        
        //PROBLEM 3: 
        PrimeChecker V = new PrimeChecker(-9);
        FactorialCalculation F = new FactorialCalculation(0);
        OddEven W = new OddEven(64);
        
        V.calculate();
        F.calculate();
        W.calculate();
        
        //PRIME CHECKER
        if (V.getResult() == 1.0){
            System.out.println(V.getNumber()+ "is a Prime Number.");
            
        }
        else {
            System.out.println(V.getNumber() + "is not a Prime Number.");
        }
        
        //FACTORIAL CALCULATION
        System.out.println("Factorial = " + F.getResult());
        
        //ODD EVEN
        if (W.getResult() == 1.0){
            System.out.println(W.getNumber() + " is an Even number.");
        }
        else {
            System.out.println(W.getNumber() + " is an Odd Number.");
        }
    }
}

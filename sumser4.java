/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week5;

import java.util.*;

/**
 *
 * @author HP
 */
public class sumser4 {
    public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
        System.out.println("Enter the value of n.");
    double n = sc.nextDouble();
    double sum= 0.0;
    for (double i= 1; i<= n; i++){
        sum += 1/i;
        System.out.print(sum + " ");
    }
        System.out.println("\n The sum of the series is "+sum);
   }
}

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
public class sumoaele2 {
    public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
    System.out.println("Enter the size of the array.");
    int size= sc.nextInt(); 
        System.out.println("Enter array elements: ");
    int[] a;
    int sum=0;
    a = new int[size];
    for (int i=0; i<size; i++){
        a[i]= sc.nextInt();
        sum= sum + a[i];
    }
    System.out.println("The sum of the elements is " +sum);
  }
}

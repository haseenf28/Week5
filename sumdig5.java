/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week5;

import java.util.*;

/*
 *
 * @author HP
 */
public class sumdig5 {
    public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
        System.out.println("Enter the number");
    int n= sc.nextInt();
    int sum= 0;
    while (n>0){
        int d = n%10;
        n= n/10;
        sum= sum + d;
    }

        System.out.println("The sum of the digits is " +sum);
    }
}
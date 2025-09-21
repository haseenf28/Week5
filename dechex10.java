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
public class dechex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose conversion:");
        System.out.println("1. Decimal to Hexadecimal");
        System.out.println("2. Hexadecimal to Decimal");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1){
        System.out.println("Enter the number to be converted to hexadecimal");
        int n= sc.nextInt();
        String s= "";
        System.out.println("Hexadecimal equivalent");
        while (n>0){
        int r= n%16;
            n= n/16;
            s= r+s;
        
        if("10".equals(s)){
            s= "A";
        }
        if("11".equals(s)){
            s= "B";
        }
        if("12".equals(s)){
            s= "C";
        }
        if("13".equals(s)){
            s= "D";
        }
        if("14".equals(s)){
            s= "E";
        }
        if("15".equals(s)){
            s= "F";
        }
    }
        System.out.println(s);
            }
    else if (choice == 2) {
            System.out.print("Enter a hexadecimal number: ");
            String hex = sc.nextLine().toUpperCase();
            int decimal = 0;
            int power = 1;
            for (int i = hex.length() - 1; i >= 0; i--) {
                char c = hex.charAt(i);
                int value;

                if (c >= '0' && c <= '9') {
                    value = c - '0';
                } else {
                    value = (c - 'A') + 10;
                }

                decimal = decimal + (value * power);
                power = power * 16;
            }

            System.out.println("Decimal value = " + decimal);

        } else {
            System.out.println("Invalid choice!");
        }
    }
}



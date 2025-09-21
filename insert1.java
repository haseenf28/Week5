/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week5;

/**
 *
 * @author HP
 */
import java.util.*;
public class insert1 {
    public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
    System.out.println("Enter the size of the array.");
    int size= sc.nextInt(); 
    int[] arr= new int[size+10];
        System.out.println("Enter the elements of the array: ");
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("How many elements do you want to insert? ");
        int count = sc.nextInt();
        for (int k = 0; k < count; k++) {
            System.out.println("Enter element to insert: ");
            int element = sc.nextInt();
            System.out.print("Enter position (0 to " + size + "): ");
            int pos = sc.nextInt();
            for (int i = size; i > pos; i--) {
                arr[i] = arr[i - 1];
            }
            arr[pos] = element;
            size++;
        }
        System.out.println("New Array:");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}




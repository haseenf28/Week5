
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class largest7 {
 public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
     System.out.println("Enter the size of the array");
     int n= sc.nextInt();
    int[] arr= new int[n];
    int i, big = 0;
    for (i=0; i<n; i++){
        arr[i]= sc.nextInt();
        arr[0]= big;
        if (arr[i]>arr[0]){
            big= arr[i];
        }
    }
        System.out.println(big +" is the greatest among all elements.");
   }
}

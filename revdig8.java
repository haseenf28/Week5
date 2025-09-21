
import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class revdig8 {
    public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
    System.out.println("Enter the number.");
    int n = sc.nextInt();
    int rev;
    String s= "";
    while (n>0){
        rev= n%10;
        n=n/10;
        s= s + rev; 
    }
        System.out.println("The reversed number is " +s);
  }
}


import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class ispali9 {
  public static void main (String[] args){
  Scanner sc= new Scanner (System.in);
  System.out.println("Enter the number.");
    int n = sc.nextInt();
    int rev = 0, d;
    int x=n;
    String s= "";
    while (n>0){
        d= n%10;
        rev= rev*10+ d;
        n=n/10;
      //  s= s + rev; 
    }
    if (rev == x){
        System.out.println("Palindrome number");
    }
    else{
        System.out.println("Not palindrome number");
    }
  }
}


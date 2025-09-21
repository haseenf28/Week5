
import java.util.*;

/**
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class facto6 {
    public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
    System.out.println("Enter the number");
    int n= sc.nextInt();
    int fact =1;
    for (int i=1; i<=n; i++){
        fact= fact*i;
        System.out.println(fact);
    }
        System.out.println("The factorial of the number is " +fact);
    }
}
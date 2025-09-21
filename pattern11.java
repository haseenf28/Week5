
import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class pattern11 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        for (int i= 1; i<= 3; i++){
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println("");
        }
        for (int i= 2; i>=1; i--){
            for (int j=i; j>=1; j--){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}

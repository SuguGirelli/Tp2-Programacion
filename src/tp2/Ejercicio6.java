/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp2;

import java.util.Scanner;

/**
 *
 * @author Niko_
 */
public class Ejercicio6 {
             public static void main(String[] args) {
                 Scanner input = new Scanner(System.in);
                 int pos = 0, neg = 0, cer = 0;
                 int x;
                 
                 
                 for (int i = 1; i <= 10; i++) {
                     System.out.println("Ingrese un número("+ i +"): ");
                      x = input.nextInt();
                     if (x > 0){
                         pos ++;
                     }else if ( x < 0) {
                         neg ++;
                     }else cer++;
                   }
                 System.out.println("Resutlados: \n Positivos: " + pos + "\n Negativos: " + neg + "\n Ceros :" + cer);
             }
    
}

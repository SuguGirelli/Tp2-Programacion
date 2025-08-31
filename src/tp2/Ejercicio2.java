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
public class Ejercicio2
{
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
    int num1,num2,num3;
         System.out.println("Por favor ingrese el 1er número: ");
         num1 = input.nextInt();
         
         System.out.println("Por favor ingrese el 2do número: ");
         num2 = input.nextInt();
         
         System.out.println("Por favor ingrese el 3er número: ");
         num3 = input.nextInt();
         
         int mayor = num1;
         if (num2 > mayor) {
             mayor = num2;
         }
         if (num3 > mayor) {
             mayor = num3;
         }
         System.out.println("El número mayor es: " + mayor);
          
         
           }          
}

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
public class Ejercicio5 {
          public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              int numero;
              int contador = 0;
              
              System.out.print("Ingrese un número, si desea terminar ingrese 0: ");
              numero = input.nextInt();
             
              while (numero != 0) {
                  if (numero % 2 == 0) {
                      contador += numero;
                  }
                  System.out.print("Ingrese un número, si desea terminar ingrese 0: ");
              numero = input.nextInt();
              }
              
              System.out.println("La suma de los números pares es de; " + contador);
       
              }
          }

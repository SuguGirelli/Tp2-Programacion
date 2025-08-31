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
public class Ejercicio4 {
       public static void main(String[] args) {
           Scanner input = new Scanner(System.in);
           double precio;
           char categoria;
           
           System.out.print("Ingrese el precio de su producto: ");
           precio = Double.parseDouble(input.nextLine());
           
           System.out.print("Ingrese la catergoria de su producto(A, B o C): ");
           categoria = input.nextLine().toUpperCase().charAt(0);
           
           switch(categoria){
               case 'A' -> System.out.println("Descuento aplicado: 10% y su Precio final: " + (precio - (precio * 0.10)));
               case 'B' -> System.out.println("Descuento aplicado: 15% y su Precio final: " + (precio - (precio * 0.15)));
               case 'C' -> System.out.println("Descuento aplicado: 20% y su Precio final: " + (precio - ( precio * 0.20)));
               default -> System.out.println("Categoria invalida.");
               }
           
           
           
           
       }
    
}

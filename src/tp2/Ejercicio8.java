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
public class Ejercicio8 {
 
            
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = input.nextDouble();
        
        System.out.print("Ingrese el impuesto del producto: ");
        double impuesto = input.nextDouble();
        
        System.out.print("Ingrese el descuento del producto: ");
        double descuento = input.nextDouble();
        
        double precioFinal = calcularPrecioFinal(precio, impuesto, descuento);
        System.out.println("El preico final del producto es: " + precioFinal);
        
    }
       public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento){
           
           double imp = precioBase * (impuesto / 100);
           double desc = precioBase * (descuento / 100);
           return precioBase + imp - desc;
       }
    
}

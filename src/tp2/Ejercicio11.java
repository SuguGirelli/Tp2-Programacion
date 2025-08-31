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
public class Ejercicio11 {
   public static double DESCUENTO_ESPECIAL = 0.10;
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Ingrese el precio del producto: ");
        double precio = input.nextDouble();
        
        calcularDescuentoEspecial(precio);
    }
    public static void calcularDescuentoEspecial(double precio){
        double decuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - decuentoAplicado;
        
        System.out.println("El descuento especial es: " + decuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
}

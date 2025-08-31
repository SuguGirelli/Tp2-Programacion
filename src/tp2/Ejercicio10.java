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
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Por favor ingrese el stock actual del producto: ");
        int stock = input.nextInt();
        
        System.out.println("Ingrese la cantidad de productos vendidos: ");
        int ventas = input.nextInt();
        
        System.out.println("Ingrese la cantidad de productos recibidos: ");
        int nuevo = input.nextInt();
        
        int stockNuevo = actualizarStock(stock, ventas, nuevo);
        System.out.println("El nuevo stock del producto es: " + stockNuevo);
        
    }
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida){
        return stockActual - cantidadVendida + cantidadRecibida;
    }
    
}

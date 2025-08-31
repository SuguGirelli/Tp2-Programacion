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
public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Por favor ingrese el peso de su paquete: ");
        double peso = input.nextDouble();
        input.nextLine();
        
        System.out.println("Por favor ingrese la zona de envío (Nacional/Internacional): ");
        String zona = input.next();
        
        System.out.println("Por favor ingrese el precio del producto: ");
        double precio = input.nextDouble();
        
        double CostoEnvio = calcularCostoEnvio(peso, zona);
        double total = calcularTotalCompra(precio, CostoEnvio);
        System.out.println("El costo de envio es de: " + CostoEnvio + "\n El total a pagar es: " + total);
        
    }
    public static double calcularCostoEnvio(double peso, String zona){
        
        if (zona.equalsIgnoreCase("Nacional")) {
            return peso * 5;
        }else if (zona.equalsIgnoreCase("Internacional")) {
            return peso * 10;
        }else {
            System.out.println("Zona invalida");
            return 0;
        }
    }
    public static double calcularTotalCompra(double precio, double costoEnvio) {
        return precio + costoEnvio;
    }
}

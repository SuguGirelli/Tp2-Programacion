/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp2;

/**
 *
 * @author Niko_
 */
public class Ejercicio13 {
    public static void main(String[] args) {
        double [] precios = {20.0,30.0,150.99,150.0,599.99};
        
        System.out.println("Precios originales: ");
        mostrarPrecios(precios, 0);
        
        precios [3] = 999.99;
        
        System.out.println("Precios modificados: ");
        mostrarPreciosActualizados(precios, 0);
        
    }
    public static void mostrarPrecios (double [] precios, int i){
        if (i < precios.length) {
            System.out.println("Precio: $" + precios[i]);
            mostrarPrecios(precios, i + 1);
        }
    }
    public static void mostrarPreciosActualizados (double [] precios, int i){
        if (i < precios.length){
            System.out.println("Precios: $" + precios [i]);
            mostrarPreciosActualizados(precios, i + 1);
        }
    }
}

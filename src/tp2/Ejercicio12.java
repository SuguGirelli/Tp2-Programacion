/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp2;
/**
 *
 * @author Niko_
 */
public class Ejercicio12 {
    public static void main(String[] args) {
        
        double [] precios =  {27.99,103.0,24.50,149.99};
        
        System.out.println("Precios originales: ");
        for (int i = 0; i < precios.length; i++) {
            double precio = precios[i];
            System.out.println("Precio: $" + precio);
        }
        precios[3] = 645.55;
                
        System.out.println("Precios modificados: ");
        for (int i = 0; i < precios.length; i++) {
            double precio = precios[i];
            System.out.println("Precio: $" + precio); 
        }
          
    }
    
}

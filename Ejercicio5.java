package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
 /* Realizar un programa que muestre las palabras ingresadas por teclado
        hasta que se ingrese la palabra "Salir"  */
    public static void main(String[] args) {
       
        String palabra;
        Scanner teclado = new Scanner (System.in);
        
        System.out.println(" Ingrese la palabra que quiera mostrar por telcado");
        palabra = teclado.next();
        
        while(!palabra.equalsIgnoreCase("Salir")){
         
        System.out.println("La palabra es " + palabra);
        palabra = teclado.next();
    }
            System.out.println("Gracias por usar nuestro programa");
        
    }
    
}


package EjercicioMoto;

import java.util.Scanner;
public class mainMoto {

  
    public static void main(String[] args) {
    
        Scanner scr = new Scanner(System.in);
        
        MOTO ninja = new MOTO("",0,false);
        System.out.println("Dime de que marca es:");
        ninja.marca = scr.nextLine();
        System.out.println("Dime la potencia en caballos: ");
        ninja.caballos = scr.nextInt();
        System.out.println("------");
        
        
        ninja.arrancar();
        
        ninja.acelerar();
        
        ninja.acelerar();
        
        ninja.mostrarInfo();
        
        
        
    }
    
}

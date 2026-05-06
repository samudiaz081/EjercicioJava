 import java.util.Scanner;
public class Ejercicio38 {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        
        
        int nota;
        int suma = 0;
        System.out.println("Dime cuanto es el macimo de notas: ");
        int contador = scr.nextInt();
        int i= 0;
        //int error= 0;
        do {            
            System.out.println("Dame una nota:");
            nota = scr.nextInt();
            
            while(nota < -1 || nota > 10){
                System.out.println("Su nota no es valida, repitala: ");
                nota = scr.nextInt();
                
            }
            i++;
            suma += nota;
        
          
            
                    
               
        } while ( nota != -1  ||contador != i );
       
        int media = suma / contador;
        
        System.out.println("Su media es: "+ media);
        
        
    }
    
}

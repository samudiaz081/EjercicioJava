
import java.util.Scanner;
public class PrimerPrograma {

  
    public static void main(String[] args) {
        Scanner scr= new Scanner(System.in);
        
        System.out.println("Dime tu nombre:");
        

        String Name = scr.nextLine() ;
        System.out.println("Dime tu DNI:");
        String DNI;
        
        DNI = scr.nextLine();
        
        
        System.out.println("Dime tu fecha de nacimiento:");
        
        String fechanaci = scr.nextLine();
        
        System.out.println("Nombre:"+Name);
        System.out.println("DNI:"+DNI);        
        System.out.println("Fecha de Nacimiento:"+fechanaci);       
                
     
        scr.close();
    }
    
}

import java.util.Scanner;

public class TrabajoEntornoDesarrollo {

   
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
                
                System.out.print("IDENTIFICADOR PERSONAL");
                System.out.print("--------------------------------");
                // Pedimos el nombre
                String nombre = scr.nextLine();         
                System.out.print("--------------------------------");

                /* Pedimos la edad, como no queremos que nos de una edad  
                 inferior a 0, hacemos un bucle */
                System.out.print("Digame su edad porfavor: ");
                int edad;
                do{
                edad= scr.nextInt();
                if (edad < 0){
                    System.out.println("Su edad es invalidad, digalo de nuevo: ");
                }
                }while (edad < 0 );
                System.out.print("--------------------------------");
                
                System.out.print(" Digame su fecha de nacimiento ");
                //Pedimos su fecha de nacimiento
                String fechaNaci = scr.nextLine();
               
        
                // Pedimos su num de dni 
                System.out.println("Dame tu dni");
                
                String dni = scr.nextLine();
                
                
                
        
        
    }
    
}

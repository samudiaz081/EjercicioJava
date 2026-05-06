import java.util.Scanner;
public class Ejercicio37 {

  
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int numero;
       
        int primer =0;
        String primero = "";

        int i = 0;
        String lista="";
        
        do{
        System.out.println("Dame un numero: ");
        numero = scr.nextInt();
        i++;
        
        lista +=  numero  + ", ";
            
        if (numero == 12){
        primero += " y la utlima posicion es "+i;
        
        }
        
        
        
        
        }
        while(numero != 0 );
        System.out.println("La lista de numeros es: " + lista);
        System.out.println("La primera posicion ha sido: "+ primero);
                

    }
    
}

import java.util.Scanner;

public class EjercicioPizarra2_14_10 {

        public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        
        
        int op; 
        
        int entrada = 10;
        int entradasv = 45; 
        int edad; 
        
        
        do {
           System.out.println("Introduce que quieres hacer:");
            System.out.println("Pulse 1 para saber cuanto debe pagar");
            System.out.println("Pulse 2 para saber cuantas entradas se han vendido");
            System.out.println("Pulse 3 para salir");
            op = scr.nextInt();
            
            
            
            switch(op){
                case 1:
                     //pedir edad
                    System.out.println("Dime tu edad");
            
                    edad = scr.nextInt();
                    
                    if( edad <5 || edad< 60){
                        System.out.println("No tienes que pagar");
                    }
                    else if( edad >=6 || edad <=15){
                        entrada = entrada / 2 ;
                        System.out.println("Pagas el 50% de la entrada: " + entrada);
                    }
                    else if( edad >=16 || edad<= 60 ){
                          System.out.println("Debes pagar:"+ entrada);      
                    }
                break;
                
                case 2: 
                    System.out.println("Se han vendido un total de:" + entradasv + " entradas ");
                break;
                
                default: System.out.println("Error, este numero no esta entre las opciones");
            }
        }while(op != 3);
            System.out.println("Adioss");
        
        
        
    }
    
}

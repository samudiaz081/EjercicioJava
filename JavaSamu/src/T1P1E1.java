import java.util.Scanner;
public class T1P1E1 {

   
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        // El ejercicio pide que pidamos al usuario un numero entre 15 y 27 incluyendolos y si no es asi de error hasta que lo introduzca bien
        /*Primero voy a crear la variable fuera del bucle y a pedirle el numero con un SOP*/
        int numU = 0;
        System.out.println("Digame un numero entre 15 y 27:");
        //Con un bucle "do" voy a hacer que recojamos el numero entre 15 y 27
        do {
            numU = scr.nextInt();
            if ( numU <15 || numU >27) {
                System.out.println("ERROR, deme su numero otra vez");
            }
        //Indicamos en el while nuestra condicion para que se repita las veces que haga falta
        } while ( numU <15 || numU >27 );
        
        
        //Ahora vamos a pasar con el dado, el enunciado dice que la maquina debe sacar un numero aleatorio entre 5 y 50 y mostrarlo por pantalla
        int numM = (int) (Math.random()*(50)+5);
        System.out.println(numM);
        //Ahora con if y else if vamos a ver quien es el que ha ganado comparandolos
        
        if (numM > numU ){
            System.out.print("La maquina tiene el numero mas alto, has perdido");
        }
            
        else if (numU > numM) {
            System.out.println("Tienes el numero mas alto, has ganado¡¡");
            
        }else{
            System.out.println("EMPATE");
        }
        
        
        
        
        
        
        
    }
    
}

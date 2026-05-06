import java.util.Scanner;
public class Ejercicio24 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.print("Dime tu nombre:...");
        String jugador1 = scr.nextLine();
         System.out.print("Dime el nombre del jugador2:...");
        String jugador2 = scr.nextLine();
        int caras = 6;
        int dado1 = (int)(Math.random()*(caras-1+1))+1;
        int dado2 = (int)(Math.random()*(caras-1+1))+1;

        System.out.println("El jugador:"+ jugador1 +"ha sacado:"+dado1);
        System.out.println("El jugador: "+ jugador2 +" ha sacado:"+dado2);
        
        if(dado1 > dado2){
            System.out.println("El jugador: "+ jugador1 +" ha ganado.");
        }
        else if (dado2>dado1 ){
            System.out.println("El jugador: "+ jugador2+ " ha ganado.");
             
            
        }else{
            System.out.println("El jugador:"+ jugador1 +" y el jugador: "+  jugador2 +" han empatado.");
        }
        }
    
}

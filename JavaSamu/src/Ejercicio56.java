import java.util.Scanner;

public class Ejercicio56 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int [] num = new int[10];
        int numMayor = 0;
        String posicion = "";
        int contador = 0;
        
        for (int i = 0; i < num.length; i++) {
            System.out.println("Dame un numero natural: ");
            num[i] = scr.nextInt();
            if (num[i] < 0) {
                System.out.println("ERROR, el numero no puede ser negativo");
                i--;
            }
            if (num[i]> numMayor){
                numMayor = num[i];     
            }
    }
        
        for (int i = 0; i < num.length ;i++) {
            if (numMayor == num[i]) {
                contador++;
                posicion+= i +" ";
            }
        }
        System.out.println("El valor maximo es: "+ numMayor);
        System.out.println("Aparace "+ contador +" veces en las posiciones: "+ posicion);
        
        
    
}
}
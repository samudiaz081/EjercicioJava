import java.util.Scanner;
public class EjercicioOcho {


    public static void main(String[] args) {
   
        Scanner scr = new Scanner(System.in);
        
        int caras = scr.nextInt();
        final int num = 1;
        int num2 = (int)((Math.random()*(caras - num + num )+ num));
        
        System.out.print("Ha salido: " + num2 );
    }
    
}

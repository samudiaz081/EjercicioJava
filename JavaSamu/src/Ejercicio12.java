
import java.util.Scanner;
public class Ejercicio12 {

   
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        final double megabyte= 1.048576;
        final double mebibyte = 0.9536743;
        
        System.out.println("Dime cuantos MB tienes para pasarlos a Mib");
        double mb = scr.nextDouble();
        double mb_mib = mb * mebibyte ;
        System.out.println("Dime cuantos MB tienes para pasarlos a Mib");
        double mib = scr.nextDouble();
        System.out.println(mib+" Megabytes son "+mb_mib+ " Mebibyte" );
        

            
        double mib_mb = mib * mebibyte;
        
        System.out.println(mb+" Megabytes son "+mib_mb+ " Mebibyte" );
        
    }
    
}

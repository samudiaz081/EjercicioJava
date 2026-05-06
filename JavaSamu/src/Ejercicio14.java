import java.util.Scanner;
public class Ejercicio14 {

    public static void main(String[] args) {
      Scanner scr = new Scanner(System.in);
      
   
        System.out.println("Dame los segundos");
      int seg = scr.nextInt();
      
      
      int total = 5349;
      final int partido = 90;
      final int min = 59;
      int min2 = seg/60 + 1;
      
      
        System.out.println("Han pasado "+ min2+ " minutos");
      
    }
    
}

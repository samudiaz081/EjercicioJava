import java.util.Scanner;
public class CuartoEjercicio {
     public static void main(String[] args) {
         
         Scanner scr = new Scanner(System.in);
         
         
         System.out.println("Dame dos numeros:");
         double m = scr.nextDouble();
         double n = scr.nextDouble();
         
         double a = m / n*(m-n);
         double b = 212.3 / m + 5 - n * 9;
         
         double c = m * 2048 / n*1024 - Math.pow(m, 2);
         double d = (int)Math.pow((3203 / m-n),n) % (Math.pow(n, 2)+ Math.pow(m,3));
         
         
         System.out.println("A) "+ a);
         System.out.println("B )"+ b);
         System.out.println("C) "+c);
         System.out.println("D) "+d);
         
     }
}

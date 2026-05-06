import java.util.Scanner;
public class Ejercicio9 {

    public static void main(String[] args) {
     Scanner scr = new Scanner(System.in);
     
        System.out.println("Dame 2 numeros para la ecuacion");
     
     double n = scr.nextDouble();
     double m = scr.nextDouble();
   
     double res = -m/n;
             
     
     
        System.out.print("El resultado a la ecuacion es: "+ res);     
   }
    
}

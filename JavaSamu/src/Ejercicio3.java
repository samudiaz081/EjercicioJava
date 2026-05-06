
import java.util.Scanner;
public class Ejercicio3 {
    
    
public static void main(String[] args){
    Scanner scr = new Scanner(System.in);
    System.out.println("Dame 5 numeros:");
    double num1 = scr.nextInt();
    double num2 = scr.nextInt();
    double num3 = scr.nextInt();
    double num4 = scr.nextInt();
    double num5 = scr.nextInt();
    
    double media = (num1 + num2 + num3 + num4 + num5)/5; 
    System.out.println("La media es:"+ media);
    
    scr.close();
    }
}

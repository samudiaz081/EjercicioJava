import java.util.Scanner;
public class EjercicioPizarra {
    public static void main(String[] args){
    Scanner scr = new Scanner(System.in);
        
    final double PULGADA = 2.52;
    System.out.print("Dame tus pulgadas:");
    double usuarioPulgada = scr.nextDouble();
    
    double cm = usuarioPulgada * PULGADA;
    
        System.out.print("Tu tele tiene un tamano de: " +cm+ "cm ");
        
        scr.close();
    }
}

import java.util.Scanner;

public class EjercicioPizarraDos {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        
        double area;
        System.out.print("Dime la base:");
        double base = scr.nextInt();
        System.out.print("Dime la altura:");
        double altura = scr.nextInt();
        
        area = base*altura /2;
                
        System.out.print("El area es: " + area);
        
    }
    
}

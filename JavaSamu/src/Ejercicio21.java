import java.util.Scanner;
public class Ejercicio21 {

    
    public static void main(String[] args) {
    Scanner scr = new Scanner(System.in);
    
    int año = scr.nextInt();
    int año4 = año % 4;
    int año100 = año % 100;
    int año400 = año % 400;
    if(año4 == 0 && año100 != 0 || año400 == 0  ){
        System.out.println("Es un año bisiesto");
    }else{
        System.out.println("El año no es bisiesto");
    }
    }
    
}

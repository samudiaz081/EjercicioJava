import java.util.Scanner;



public class Ejercicio25 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int num = scr.nextInt();
        int num1 = num % 2;
        final int cero = 0;
        if ((num>=9999)&&(num <= 999999)){
                if(num1 == cero){
                    System.out.print("Es par y  tiene mas de 5 cifras");
                }else{System.out.print("Tiene mas de 5 cifras pero es impar");}
        }else {
        System.out.print("El numero es no llega a 5 cifras");
        
    } 
}
}

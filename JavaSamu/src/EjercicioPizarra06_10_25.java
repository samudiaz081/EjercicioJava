import java.util.Scanner;
public class EjercicioPizarra06_10_25 {

    
    public static void main(String[] args) {
       Scanner scr = new Scanner(System.in);
       
       
       double precio = 20;
       double pagar = 20;
       int edad = scr.nextInt();
       
       if (edad <5 || edad >= 66){
           System.out.println("Es gratis");
       }
       else if(edad>=5 && edad >= 12){
         pagar = 20 - precio * 0.25;
           System.out.println("Tiene un 25% de descuento: "+ pagar);
       }
       else if(edad >=13 && edad <=50){
           
           System.out.println("Tiene que pagar: "+ pagar);
               }
       else if (edad>=51 && edad <= 65){
        pagar = 20 - precio * 0.75 ;
           System.out.println("Tiene un 75% de descuento: "+ pagar);
               }      
           
       
    }
    
}

import java.util.Scanner;
public class EjercicioCinco {


    public static void main(String[] args) {
       Scanner scr = new Scanner(System.in);
       
       
       double seg = scr.nextDouble();
       final double min =  seg/60; 
       final double h =  min/60;
       
       System.out.print(h+" horas, "+min+" minutos y "+ seg + "segundos");
      
    }
    
}

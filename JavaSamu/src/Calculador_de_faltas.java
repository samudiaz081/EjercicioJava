import java.util.Scanner;
public class Calculador_de_faltas {

    
    public static void main(String[] args) {
        
        System.out.print("Dime cuantas horas tienes a la semana:");
        Scanner scr = new Scanner(System.in);
        
        
        double horasSemanaAsignatura = scr.nextInt();
        
        final double SEMANAS = 11;
        
        double horasTotales = SEMANAS * horasSemanaAsignatura;
        final double MAXIMODEFALTAS = 15; 
        
        double maximodefaltas = horasTotales * (MAXIMODEFALTAS / 100)   ;
        
        System.out.println("El maximo de horas que puedes faltar es: " + maximodefaltas + "%");
        
            }
    
}

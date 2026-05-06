import java.util.Scanner;
public class Ejercicio47 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        String op = "";
        System.out.println("Dame un saldo mayor a 100");
        double monedero=0;
        do {
            
            monedero = scr.nextInt();
            if(monedero < 100){
                System.out.println("Dime cuanto dinero tienes  de nuevo");
            }
            
        } while (monedero <100);
        do {
        System.out.println("Cuanto dinero quieres apostar? ");
        double apuesta = 0;
            do {
            apuesta = scr.nextInt();
            if (monedero < apuesta){
                System.out.println("No tienes suficiente saldo, introduzca de nuevo su apuesta");
            }
            }while(apuesta > monedero);
        
            
        int dado1U = (int) (Math.random() * (6) + 1);
        int dado2U = (int) (Math.random() * (6) + 1);
        int dadoU = dado1U + dado2U;
        System.out.println("Has sacado: " + dadoU);
            System.out.println("---------------------------------");
        int dado1M = (int) (Math.random() * (6) + 1);
        int dado2M = (int) (Math.random() * (6) + 1);
        int dadoM = dado1M + dado2M;
        System.out.println("La maquina ha sacado:" + dadoM); 
          System.out.println("---------------------------------");
        
        if ( dadoM == dadoU){
            System.out.println("Empate");
        }
        else if (dadoM > dadoU){
            System.out.println("Has perdido, se te restara"+ apuesta + " a tu saldo");
            
            monedero = monedero - apuesta;
            
            System.out.println("Tu saldo actual es de: "+monedero); 
        
        }
        else if (dadoM< dadoU){
            double ganancia = 0;
            ganancia = apuesta *0.83;
            System.out.println("Has ganado " + ganancia+" euros");
            monedero = ganancia + monedero;
            System.out.println("Tu saldo es: " + monedero );
        }
        
            System.out.println("Quieres volver a jugar? Si para volver a jugar, No para no jugar mas.");
            op = scr.next();
             System.out.println("---------------------------------");         
        }while ( op.equals("Si") && ( monedero != 0) ); {
        if(monedero == 0){
            System.out.println("Lo sentimos no le queda saldo");
        }
        System.out.println("Muchas gracias por jugar");    
        }
    }
    
}

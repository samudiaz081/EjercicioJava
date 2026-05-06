import java.util.Scanner;
public class Parkingg {
    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        String matriculadada = scr.nextLine();
        //Declara la matricula que tenemos 
        String matriculaguardada = "xxx";
        double cuota = 0.23;
        // la cuota
        int tiempo = (int)(Math.random()*(3600-600+1)+1);
        int tiempo_min =  tiempo / 60;
        
       
        double deuda;
        if(matriculadada.contentEquals(matriculaguardada)){
            if(tiempo <= 600){
                
                System.out.println("Ha pasado menos de 10min, puede salir gratis.");
                }
            else if (tiempo >= 1800){
                cuota = 0.40;
                deuda =  (double)tiempo_min * cuota - (10 * cuota);
                System.out.println("Tienes que pagar: " + deuda+ " euros llevas en el parking: "+ tiempo_min+ " minutos");
            }
             else if (tiempo >= 900) {
                cuota = 0.30;
                deuda =  (double)tiempo_min * cuota - (10 * cuota);
                System.out.println("Tienes que pagar: " + deuda+ " euros llevas en el parking: "+ tiempo_min+ " minutos");
            }
            else if (tiempo >= 600){
                deuda =  (double)tiempo_min * cuota - (10 * cuota);
                deuda = Math.round(deuda);
                System.out.println("Tienes que pagar: " + deuda+ " euros llevas en el parking: "+ tiempo_min+ " minutos");
            
            }
                
           
            
            
                        
                
                
                    
        else{ System.err.println("ERROR su matricula no ha sido encontrada");
        
                }
    }
    
}
}
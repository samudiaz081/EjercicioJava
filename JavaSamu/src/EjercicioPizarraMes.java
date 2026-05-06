import java.util.Scanner;

public class EjercicioPizarraMes {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
    
        String mes = scr.nextLine();
        
       
        if(mes.equals("diciembre")|| mes.equals("enero")||mes.equals("febrero")){
            System.out.println("Es invierno");
        }
        else if(mes.equals("marzo")||mes.equals("abril")||mes.equals("mayo")){
            System.out.println("Es primavera");
        } 
        else if(mes.equals("junio")||mes.equals("julio")||mes.equals("agosto")){
            System.out.println("Es verano");
        }
        else if (mes.equals("septiembre")||mes.equals("octubre")||mes.equals("noviembre")){
            System.out.println("Es otono");
    } else {
    System.out.println("ERROR");
    }   
}
}

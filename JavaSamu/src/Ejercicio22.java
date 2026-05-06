import java.util.Scanner;
public class Ejercicio22 {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        System.out.println("Dame un mes");
        
        int mes = scr.nextInt();
        
        System.out.println("Dame un año");
        
        
        int año = scr.nextInt();
        
        switch(mes){
            case 1:
                System.out.print("31 dias");
            break;
            
            case 2:
                if(año %4 == 0 && año%100 != 0 || año%100 == 0){System.out.print("29 dias");}
                else{System.out.print("28 dias");}
            break;
            
            case 3:
                System.out.print("31 dias");
            break;
            
            case 4:
                System.out.print("30 dias");
            break;
            
            case 5:
                System.out.print("31 dias");
            break;
            
            case 6:
                System.out.print("30 dias");
            break;
            case 7:
                System.out.print("31");
            break;
            
            case 8:
                System.out.print("31 dias");
            break;
            case 9:
                System.out.print("30 dias");
            break;
            
            case 10:
                System.out.print("31 dias");
            break;
            case 11:
                System.out.print("30 dias");
            break;
            
            case 12:
                System.out.print("31 dias");
            break;
        }
        
        
    }
    
}

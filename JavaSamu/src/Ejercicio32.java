import java.io.SequenceInputStream;
import java.util.Scanner;
public class Ejercicio32 {

    
    public static void main(String[] args) {
       Scanner scr = new Scanner(System.in);
       
       
       int num;
       int div2;
       int div3; 
       
       
       do {   
            
       num = scr.nextInt();
       div2 = num %2;
       div3 = num %3;
            
        }while(div2 != 0 || div3 != 0 );
       
        System.out.println("Este es "+ (num /2) +" "+(num/3));
        
        
    }
    
}

import java.util.Scanner;

public class Ejercicio45 {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        double n = 0;
        
        
        do {            
            System.out.println("Dame un numero");
            n = scr.nextInt();
        } while (n<10);
        
        for(int i = 1; i<=n ; i++ ){
            
            if (i % 3 != 0 && i % 5 != 0){
                System.out.print(i+", ");
            }
            
            else if ( i % 3 == 0 && i % 5 != 0) {
                System.out.print("FIZZ ");
                
            }
            else if ( i % 5 == 0 && i % 3 !=0){
                System.out.print("BUZZ ");
            }
            
            else if (i % 3 == 0 && i % 5 == 00){
                System.out.print("FIZZBUZZ ");
            }
            
            
            }
        }


    
    
}

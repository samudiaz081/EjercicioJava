import java.util.Scanner;
public class EjercicioPizarra_15_10 {


    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        
        int ini ;
        
        
        
        int fin;
        int res = 0;
        int i;
        do{
        System.out.println("Dame el inicio");
            ini = scr.nextInt();
            System.out.println("Dame el numero mas grande");
            fin = scr.nextInt();
            
            
            
            
        }while ( ini  <= 0 || fin <= 0 );
        
        
        
        for ( i = ini ; i < fin; fin--){            
           res +=  fin;
        }
        System.out.println(res + i);
            
       
        
  }
    
}

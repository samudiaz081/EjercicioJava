import java.util.Scanner;

public class erjercicioPizarra29_10_2 {

 
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int[] lista = new int[5];
        int[] otro = new int[5];
        
        for(int i=0; i< lista.length ; i++){
            
            System.out.println("Dame un numero para la celda "+ i +" :");
        lista[i]= scr.nextInt();
        otro[i] = lista[i];
          
        }
        for(int i =0 ; i< lista.length;i++){
              System.out.print(lista[i]+" ");
          
        }
         System.out.println(" ");
           for(int i =0 ; i< lista.length;i++){
              
            System.out.print(otro[i]+" ");
        }
    }
    
}

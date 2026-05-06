import java.util.Scanner;
public class ejercicioCopilot1 {

    
    public static void main(String[] args) {
       //EJERCICIO 1 
        Scanner scr = new Scanner(System.in);
        
        int [][] matriz = new int [2][3];
        
        for (int i = 0; matriz.length >i; i++) {
            for (int k = 0; k < matriz[i].length ; k++) {
                matriz[i][k] = scr.nextInt();
            }
            
        }
        for(int i = 0; i<matriz.length; i++){
            for (int k = 0; k < matriz[i].length; k++) {
            System.out.print(" "+matriz[i][k]);
        }
        System.out.println();
        }
    }
    
}

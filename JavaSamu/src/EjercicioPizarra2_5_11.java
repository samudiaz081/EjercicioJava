import java.util.Scanner;
public class EjercicioPizarra2_5_11 {

    
    public static void main(String[] args) {
    Scanner scr = new Scanner(System.in);
    
    
    
    int num = 0;
        System.out.println("Dame un numero positivo");
        do {
            num = scr.nextInt();
        } while (num<0);
    
    int [][] matrix = new int [num][num];
    
        for (int i = 0; i < matrix.length; i++) {
            matrix[i][i] = 1 ;
        }
    
    



    }
    
}

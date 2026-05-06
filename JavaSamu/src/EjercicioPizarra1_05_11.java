import java.util.Scanner;
public class EjercicioPizarra1_05_11 {

 
    public static void main(String[] args) {
    Scanner scr = new Scanner(System.in);
    
    int [][] array = new int [3][3];
    int num = 0;
    for(int i = 0 ; i< array.length; i++){
        for(int j = 0; j< array[i].length; j++){
             System.out.println("Dame un numero positivo, si es negativo tendras que volver a introducirlo");
            do {      
               
                num = scr.nextInt();
                

            } while (num<0);
            array[i][j]= num;
        }
    }
    }
    
}

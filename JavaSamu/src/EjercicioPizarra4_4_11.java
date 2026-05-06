import java.util.Scanner;

public class EjercicioPizarra4_4_11 {


    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        int tam=0;
        
        System.out.println("Dame el tamaño del array");
        
        do {
            tam = scr.nextInt();
            if (tam<0) {
                System.out.println("ERROR");
            }
            
        } while(tam<0);
        
        int [] array = new int [tam];
        
        for (int i = 0; i < array.length; i++) {
            array[i]=(int) Math.random()*((12-2+1)-2);
        }

    }
    
}

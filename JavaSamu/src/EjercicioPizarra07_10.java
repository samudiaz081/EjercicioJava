import java.util.Scanner;
public class EjercicioPizarra07_10 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int num1 = scr.nextInt();
        String recuento="";
        int res = 0;
        int vuelta = 0;
        
        while (num1 != 0){
            recuento = recuento + num1+" ";
            res = res + num1;
            vuelta ++;
            num1 = scr.nextInt();
        }
        System.out.println("Ha metido "+vuelta+" numeros");
        System.out.println("La suma de todos es: "+res);
        System.out.print("Estos son los numeros introducidos..."+recuento);
    }
    
}

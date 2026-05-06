import java.util.Scanner;
public class Ejerciciopizarra29_9 {

 
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int num1 = scr.nextInt();
        int num2 = scr.nextInt();
        if (num2 >=0 ){
            num1 = num2;
        }
        System.out.println(num1);
    }
    
}

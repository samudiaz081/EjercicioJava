import java.util.Scanner;

public class EjercicioPizarra2_30_09 {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        System.out.println("Dame dos numeros:");
        int num1 = scr.nextInt();
        int num2 = scr.nextInt();
        
        System.out.println("1 Calcular la suma:");  
        System.out.println("2 Calcular la resta:");
        System.out.println("3 Calcular la divi:");
        System.out.println("4 Calcular el resto");
        System.out.print("Elige una opcion...");
        int option = scr.nextInt();
        
        
        
        switch (option) {
            case 1:
                System.out.print(num1+num2);
                break;
            case 2:
                            System.out.println(num1-num2);

                break;
                
            case 3:
                            System.out.println (num1/num2);

                break;
                
            case 4:
                            System.out.println (num1%num2);

                break;
            default:
                System.out.println("ERROR");
               
        }
    
    }
    
}

import java.util.Scanner;
public class EjercicioPizarra_14_10 {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        int suma = 0;
        int num;
        int media;
        int contador = 0;
        
        String sum = " ";
        
        
        do{
            System.out.println("Dame un numero:"); 
            num = scr.nextInt();
            suma = suma + num;
            sum = sum+" "+num;
            contador ++;
            media = suma / contador;
            
                    
                    
            if(num != 0 ){
                System.out.println("Error");
                           }
            
        }while(0 != num );
        System.out.println("La suma de todos los numeros es: " + suma);
        System.out.println("La media de todos los numeros es: "+ media);
        System.out.println("La lista de numeros es: "+ sum);
            
            
   
        
    }
    
}

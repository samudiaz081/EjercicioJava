import java.util.Scanner;
public class EjercicioPizarra2_07_10 {

   
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        final  String email = "pakitasalas@gmail.com";
        final  String contraseña = "Uno123abc";
        
        int intentos = 0;
        String Uemail = scr.nextLine();
        
        String Ucontraseña = scr.nextLine();
        
        while (!email.equals(Uemail)&& !contraseña.equals(Ucontraseña) && intentos <= 2 ) {
            System.out.println("Has cometido algun error, intentalo de nuevo");
            intentos++;
            System.out.println("Repita la contraseña");
            Uemail = scr.nextLine();
            Ucontraseña = scr.nextLine();
            
        }
        if (intentos <=2) {
            System.out.println("Bienvenido");

        }else{            System.out.println("ERROR DEMASIADOS INTENTOS");
}
        
        
        
        
        
        

    }
    
}

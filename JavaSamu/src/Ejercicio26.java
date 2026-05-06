import java.util.Scanner;
public class Ejercicio26 {


    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Digame su nombre de usuario: ");
        String nick = scr.nextLine();
        System.out.println("Digame su email: ");
        String email = scr.nextLine();
        System.out.println("Digame su contraseña: ");
        int contraseña = scr.nextInt();
        
        final String emailUsuario = "samuelito";
        final int contraseñaUsuario = 1234;
        
        int codigo = (int) (Math.random()*(9999 - 1000+1)+1000);
        
        if(email.contentEquals(emailUsuario)&& contraseña == contraseñaUsuario){
            System.out.println("Este es tu codigo: "+codigo);
             
        }else{System.out.println("ERROR");}
        
            System.out.println("Vuelva a decir su email:");
            email = scr.next();
            System.out.println("Vuelva a introducir su contraseña:");
            contraseña = scr.nextInt();
            System.out.println("Digame su codigo de seguridad dado previamente");
        int codigo2 = scr.nextInt();
        
        if (email.contentEquals(emailUsuario)&& contraseña == contraseñaUsuario && codigo== codigo2 ){
            System.out.println("Verificacion aceptada.");
            System.out.println("Bienvenid@: "+ nick);
        }else{System.out.println("Error");}
        
    }
    
}

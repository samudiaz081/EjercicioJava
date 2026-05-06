import java.util.Scanner;
public class T1P1E3 {

   
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
    
        //Agrego las variables
        double media = 0;
        int Nnota = 0;
        double nota = 0;
        
        int menoresQ5 = 0;
        
        int entre5y6 = 0;
        
        int entre7y8 = 0;
        int masQ9 = 0;
        
        
        //Pido el numero de notas
        System.out.println("Cuantas notas me va a dar?");
        //Atraves de un bucle "do" me encargo que le numero de notas que me vaya a dar este correcto
        do {
            Nnota = scr.nextInt();
            if (Nnota < 3 || Nnota > 10){
            System.out.print("Repitame su numero de notas, el minimo debe de ser 3:");
            }
        } while (Nnota < 3 || Nnota > 10);
        //Como me ha dado el numero de notas que vamos a usar
        //sabemos el numero de vueltas exacta que hay que dar en el bucle por lo que usaremos "for"
        
        for (int i = 1; i <= Nnota; i++) {
            System.out.println("Dame tu nota num " + i);
            //dentro del propio "for" uso un "do" para pedir las notas y  asegurarme que las notas que me de el usuario van a estar bien
            do {
                nota = scr.nextDouble();
                
                if (nota > 10 || nota< 0){
                    System.out.println("Erro, el valor no es correcto");
                }
                
                //Mediante varios "if" las clasifico segun como el enunciado nos ha pedido
                if (nota > 0 && nota < 10) {
                
                media = media + nota;
                
                }
                if(nota < 5){
                    menoresQ5 ++;
                }
                else if (nota == 5 || nota == 6) {
                    entre5y6++;
                }
                else if (nota == 7 || nota == 8) {
                    entre7y8++;
                }
                else if (nota == 9 || nota == 10){
                    masQ9++;
                }
                
                
            } while (nota > 10 || nota< 0);
            
            
            
            
            
        }
            media = media / Nnota;
        System.out.println("Tu nota media es:" +media);
        System.out.println("Has suspendido: " +menoresQ5);
        System.out.println("Has aprobado: "+ entre5y6 );
        System.out.println("Has sacado: "+ entre7y8+" notables.");
        System.out.println("Has sacado: "+ masQ9 + " sobresalientes." );
    
           
    }
    
}

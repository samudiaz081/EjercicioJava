import java.util.Scanner;
public class T1P4E2 {

    
    public static void main(String[] args) {
     Scanner scr = new Scanner(System.in);
        
     
     
        int numU = 0;
        //Mediante un "do" pedimos un numero y nos aseguramos que sea entre 3 y 10
        do {  
            System.out.print("Introduzca un tamaño entre 3 y 10: ");
            numU = scr.nextInt();
            if (numU<3 || numU>10) {
                System.out.println("ERROR. El numero introducido no esta en el rango indicado.");
            }
            
        } while (numU<3|| numU>10);
        
        //Creamos un array de numeros decimales con la longitud del numero que nos han indicado el usuario anteriormente
        double [] notasAcademicas = new double[numU];
        //Solicitamos las notas, si la nota no esta en el rango indicado con un "if" le restaremos 1 al contador para que no cuente esta vuelta y 
        // diremos que esta nota es incorrecta.
        System.out.println("Solicitando notas:");
        for (int i = 0; i < notasAcademicas.length; i++) {
       
            notasAcademicas[i]= scr.nextDouble();
            if (notasAcademicas[i]<0 || notasAcademicas[i]>10) {
                System.out.println("ERROR. Nota incorrecta!!");
                i--;
            }
            
        }
        //Creamos suma, menor y mayor para poder acabar el ejercicio
        double suma = 0;
        double menor = Double.POSITIVE_INFINITY;
        double mayor = Double.NEGATIVE_INFINITY;
        //Con un bucle y varios if hago que salgan las notas y comas, ademas clasifico cual es el menor y el mayor de las notas
        System.out.print("Notas: ");
        for (int i = 0; i < notasAcademicas.length; i++) {
            System.out.print(notasAcademicas[i]);
            if(i<notasAcademicas.length-1){
                System.out.print(",");
            }
            if (notasAcademicas[i]<menor) {
                menor = notasAcademicas[i];
            }
             if (notasAcademicas[i]>mayor) {
                mayor = notasAcademicas[i];
            }
            
            suma += notasAcademicas[i];
             
        }
        //Saco la media, la nota mayor y la menor.
        System.out.println(" ");
        System.out.println("Media: " + suma/numU);
        System.out.println("Mayor nota: "+ mayor);
        System.out.println("Menor nota: "+ menor);
    }
    
}

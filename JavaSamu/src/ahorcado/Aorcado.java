package ahorcado;


import java.util.Scanner;

public class Aorcado {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        System.out.println("JUEGO DEL AHORCADO");

        //Palabra con la que se juega
        System.out.println("Dame una palabra para jugar");
        String palabra = scr.nextLine();

        //aorcado
        char[][] tablero = new char[8][11];

        //Letras que va a tener la palabra
        char[] letraP = new char[palabra.length()];

        //La comparacion en oculto
        char[] letrasMostradasP = new char[palabra.length()];

        // Bucle para que letra del String palabra se meta en cada unoo 
        // de los arrays
        for (int i = 0; i < letraP.length; i++) {
            letraP[i] = palabra.charAt(i);
        }

        // Cada letra de la palabra esta oculta por un asterisco
        for (int i = 0; i < letrasMostradasP.length; i++) {
            letrasMostradasP[i] = '*';
            System.out.print(letrasMostradasP[i]);

        }
        System.out.println("");

        //La letra q introduce el jugador
        System.out.print("Empieza dandonos la primera letra...");
        String a = scr.next();
        char letra = a.charAt(0);

        //Se compara con los asteriscos
        for (int i = 0; i < letrasMostradasP.length; i++) {

            if (letra == letraP[i]) {
                letrasMostradasP[i] = letraP[i];
            }
        }

        int vidas = 9;

        do {

            for (int i = 0; i < tablero.length; i++) {
                for (int j = 0; j < tablero[i].length; j++) {
                    tablero[i][j] = '*';

                    System.out.print(tablero[i][j]);
                }
                System.out.println();

            }
            System.out.println("--------------------");
            System.out.println("Palabra por adivinar ");
            for (int i = 0; i < letrasMostradasP.length; i++) {
                System.out.print(letrasMostradasP[i]);

            }
            System.out.println();
            System.out.println("Dame una letra");

            a = scr.next();
            letra = a.charAt(0);
            for (int i = 0; i < letrasMostradasP.length; i++) {

                if (letra == letraP[i]) {
                    letrasMostradasP[i] = letraP[i];
                } else {
                    vidas--;

                }

            }

        } while (vidas != 0);

        System.out.println("Has ganado, la palabra era: "+ palabra);

        
        
        
    }
}

package practicaSegundoTrimestre;

import java.util.ArrayList;
import java.util.Scanner;

public class T2P3E1 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        ArrayList<String> matricula = new ArrayList<>();
        /* He usado el Array list ya que asi mediante la matricula voy a poder buscar el modelo ya que es un valor unico que nos pide
        pero en el caso de pedirnos mas valores si que usaria otro como puede ser el mapa y asi usar la matricula como key y al buscarlo
        podria salir los datos del coche o el dueño por ejemplo*/

        for (int i = 0; i < 10; i++) {
            System.out.println("Dame una matricula");

            matricula.add(scr.next());

        }
        System.out.println("Hay un totla de:" + matricula.size() + " matriculas");
        System.out.println("");
        for (String string : matricula) {
            System.out.print(" " + string);

        }
        System.out.println("");
        System.out.println("¿Cual matricula deseas buscar?");
        String matriculaDada = scr.next();

        boolean encontrado = false;

        for (String encontrar : matricula) {
            if (matriculaDada.equals(encontrar)) {
                encontrado = true;
            }
        }
        if (encontrado) {
            System.out.println("El coche se encuentra en nuestro taller");
        } else {
            System.out.println("El coche no se encuentra en nuestro taller");
        }

    }

}

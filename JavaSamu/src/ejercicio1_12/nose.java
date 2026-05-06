package ejercicio1_12;

import java.util.Scanner;

public class nose {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        lampara lampA = new lampara("Verde", "Lampara de Ikea", 1, 20.2);
        lampA.encender();
        lampA.mostrarInfo();
        System.out.println("-------------------");
        lampara lampB = new lampara("Azul", "Lampara del worten", 3, 21.2);
        System.out.println("Dame el color");
        lampB.color = scr.nextLine();
        System.out.println("Cual es el modelo");
        lampB.modelo = scr.nextLine();
        System.out.println("Cuantas bombillas necesita?");
        lampB.numBombillas = scr.nextInt();
        System.out.println("Cual es su potencia");
        lampB.potencia = scr.nextDouble();

        lampB.apagar();
        lampB.apagar();
        lampB.mostrarInfo();

    }

}

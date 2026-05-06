package Ejercicio98;

import java.util.Scanner;

public class Test98 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        Vehiculo[] lista = new Vehiculo[5];

        System.out.print("Dame un numero:");
        int num = scr.nextInt();
        lista[0] = new Coche(100, 2, "Rojo", 4);
        lista[1] = new Camioneta(100, 70, 90, "amarillo", 6);
        lista[2] = new Bicicleta("urbana", "verde", num);
        lista[3] = new Motocicleta(200, 120, "deportiva", "rojo", 3);
        lista[4] = new Vehiculo("a", 3);

        int cont = 0;
        for (int i = 0; i < lista.length; i++) {
           
            if (lista[i].ruedas == num) {
                cont++;

            }
            
            if(lista[i] instanceof Bicicleta){
                ((Bicicleta)lista[i]).tocarTimbre();
            }
        }
        System.out.println(" \n Se han encontrado " + cont + " vehculos con " + num + "ruedas");
        
        
        
    }

}

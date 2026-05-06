package Ejercicio99;

import java.util.ArrayList;

public class Personajes {

    protected String nombre;
    protected ArrayList<Integer[]> posicion;
    protected double puntosVida;
    protected double puntosEscudo;
    protected double puntosAtaque;

    public Personajes(String nombre, ArrayList<Integer[]> posicion, double puntosVida, double puntosEscudo, double puntosAtaque) {
        this.nombre = nombre;

        this.posicion = new ArrayList<Integer[]>();
        for (int i = 0; i < posicion.size(); i++) {
            for (int j = 0; j < posicion.get(i).length; j++) {
                if (posicion.get(i)[j] < 0) {
                    posicion.get(i)[j] *= -1;
                }
                  this.posicion = posicion;

            }
        }

        this.puntosVida = puntosVida;
        this.puntosEscudo = puntosEscudo;
        this.puntosAtaque = puntosAtaque;
        puntosPositivos();
    }

    public void cordPositivas() {
        int x = 0;
        if (x < 0) {

        }

    }

    public void puntosPositivos() {
        if (this.puntosAtaque < 0) {
            this.puntosAtaque *= -1;
        }
        if (this.puntosVida < 0) {
            this.puntosVida *= -1;
        }
        if (this.puntosEscudo < 0) {
            this.puntosEscudo *= -1;
        }
    }

    /*public void desplazarse(int x, int y) {
        this.posicion. += x;
        this.posicion.get(x[y])+ = y;
    
    
    }*/
    
    
    
    
    
    
    
}

package Ejercicio99;

public class Habilidad {

    String nombre;
    private double coste_mana;
    int nivel;
    char teclaAsignada;
    private double dañoBasico;

    public Habilidad(String nombre, char tecla) {
        this.nombre = nombre;
        this.teclaAsignada = tecla;
        this.nivel = 1;
        this.calculoManaDaño();

    }

    public void calculoManaDaño() {
        this.coste_mana = Math.random() * (10 + 1) + (this.nivel / 2);
        this.dañoBasico = Math.random() * (20 - 5 + 1) + (this.coste_mana / 3);

    }

    public void subirNivel() {
        this.nivel += 1;
        this.calculoManaDaño();
    }

}




package practica14_04_2026;

public class hunter {

    // Sus atributos
    private String nombre;
    private String gremio;
    private int mana;
    private int edad;
    private habilidad[] habilidad;

    public hunter(String nombre, String gremio, int mana, int edad) {
        this.nombre = nombre;
        this.gremio = gremio;
        this.mana = mana;
        this.edad = edad;
        this.habilidad = new habilidad[9];
    }

    public hunter(String nombre, String gremio, int mana, int edad, habilidad h) {
        this.nombre = nombre;
        this.gremio = gremio;
        this.mana = mana;
        this.edad = edad;
        this.habilidad = new habilidad[9];

        boolean aprendida;
        int i = -1;
        do {
            i++;
            if (habilidad[i] == null) {
                this.habilidad[i] = h;
                aprendida = true;
            } else {
                aprendida = false;

            }
        } while (i != 9 || aprendida == false);
    }

    public boolean aprenderHabilidad(habilidad nueva) {
        boolean aprendida;

        int i = -1;
        do {
            i++;
            if (habilidad[i] == null) {
                this.habilidad[i] = nueva;
                aprendida = true;
            } else {
                aprendida = false;
            }

        } while (i != 9 || aprendida == false);

        return aprendida;
    }

    public void ejecutarHabilidad(int num) {
        if (this.habilidad[num].getCoste_mana() > this.mana) {
            System.out.println(this.nombre + " no tiene mana para ejecutar " + this.habilidad[num].getNombre());
        } else {
            System.out.println(this.nombre + " realiza la habilidad " + this.habilidad[num].getNombre() + " y gasta " + this.habilidad[num].getCoste_mana());

        }

    }

    public String toString() {
        String info = "Edad:" + this.edad + "/n mana: " + this.mana + " /n habilidad que conoce :  ";
        for (int i = 0; i < 9; i++) {

            if (this.habilidad[i] != null) {
                info += this.habilidad[i] + "/n";
            }
        }

        return info;
    }

}

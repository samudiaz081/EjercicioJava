package ejercicio76;

public class monstro {

    String nombre;
    int energia;
    int vidasTotal;
    int hambre;
    boolean vivo;

    public monstro(String nombre) {

        this.nombre = nombre;
        this.vidasTotal = 7;
        this.energia = 10;
        this.hambre = 3;
        this.vivo = true;

    }

    private void vive() {
        if (this.vidasTotal <= 0) {
            this.vivo = false;
            this.energia = -1;
            this.hambre = -1;
            this.vidasTotal = -1;
        }

    }

    private void comprobarMax() {
        vive();
        if (this.energia > 10) {
            this.energia = 10;
        }
        if (this.hambre > 3) {
            this.hambre = 3;
        }
        if (this.vidasTotal > 7) {
            this.vidasTotal = 7;
        }

    }

    private void perderVida() {
        if (this.hambre <= 0 && this.vidasTotal > 0) {
            this.vidasTotal -= 1;
            this.energia = 10;
            this.hambre = 3;
            this.vivo = true;
        }
        if (this.energia <= 0 && this.vidasTotal > 0) {
            this.vidasTotal -= 1;
            this.energia = 10;
            this.hambre = 3;
            this.vivo = true;

        }
        vive();

    }

    public void jugar() {
        if (vivo) {
            this.energia -= 3;
            this.hambre -= 1;
            perderVida();

        } else {
            System.out.println("Esta muerto no puede realizar acciones");

        }

    }

    public void comunicarse() {
        if (vivo) {
            this.energia -= 1;
        } else {
            System.out.println("Esta muerto no puede realizar acciones");

        }
        perderVida();
    }

    public void comer(boolean comidaFav) {
        if (vivo) {
            this.energia -= 1;
            this.hambre += 2;
            if (comidaFav) {
                this.hambre += 1;

            }
            comprobarMax();
            perderVida();
        } else {
            System.out.println("Esta muerto no puede realizar acciones");

        }

    }

    public void dormir() {
        if (vivo) {
            energia += 5;
            comprobarMax();
        } else {
            System.out.println("Esta muerto no puede realizar acciones");

        }

    }

}

package EjercicioMoto;

public class MOTO {

    String marca;
    int caballos;
    double velocidad;
    boolean arrancada;

    public MOTO(String marca, int caballos, boolean arrancada) {
        this.marca = marca;
        this.caballos = caballos;
        this.velocidad = 0;
        this.arrancada = arrancada;

    }

    public void arrancar() {
        if (!arrancada) {
            arrancada = true;
        }
    }

    public void parar() {
        if (arrancada) {
            arrancada = false;
            this.velocidad = 0;
        }
    }

    public void acelerar() {
        if (arrancada) {
            this.velocidad = this.velocidad + 10;
            if (this.velocidad >= 200) {
                this.velocidad = 200;
            }
        }

    }

    public void frenar() {
        if (arrancada) {
            this.velocidad = this.velocidad - 10;
            if (this.velocidad <= 0) {
                this.velocidad = 0;
            }
        }

    }

    public void mostrarInfo() {
        System.out.println("Es de la marca: " + this.marca);
        System.out.println("Su potencia en caballos es de: " + this.caballos);
        if (arrancada) {
            System.out.println("La moto esta arrancada y mantiene una velocidad de : " + this.velocidad);
        } else {
            System.out.println("La moto esta apagada");
        }

    }
}

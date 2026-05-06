package ejercicio1_12;

public class lampara {

    String color;
    String modelo;
    int numBombillas;
    double potencia;
    boolean interruptor; //T-Encendido F-False

    public lampara(String color, String modelo, int numBombillas, double potencia) {
        this.color = color;
        this.modelo = modelo;
        this.numBombillas = numBombillas;
        this.potencia = potencia;
        this.interruptor = false;

    }

    public void encender() {
        if (!this.interruptor) {
            interruptor = true;
        }

    }

    public void apagar() {
        if (this.interruptor) {
            interruptor = false;
        }
    }

    public void mostrarInfo() {
        System.out.println("Modelo:" + this.modelo);
        System.out.println("Color:" + this.color);
        System.out.println("Potencia:" + this.potencia);
        System.out.println("Num bombillas:" + this.numBombillas);

        if (this.numBombillas == 1) {
            if (this.interruptor) {
                System.out.println("La bombilla esta encendida");
            } else {
                System.out.println("La bombilla esta apagada");
            }

        } else {
            if (this.interruptor) {
                System.out.println("Las bombillas estan encendidas");
            } else {
                System.out.println("Las bombillas estan apagadas");
            }
        }

    }

}

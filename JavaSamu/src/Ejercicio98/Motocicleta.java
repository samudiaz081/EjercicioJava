
package Ejercicio98;


public class Motocicleta extends Bicicleta{
    int velocidad;
    int cilindrada;

    public Motocicleta(int velocidad, int cilindrada, String tipo, String color, int ruedas) {
        super(tipo, color, ruedas);
        this.velocidad = velocidad;
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        String res = super.toString();
        res += " su velocidad es de " + this.velocidad + " su cilindrada de " + this.cilindrada;
        return res;

    }
    
    
    
            
            
}

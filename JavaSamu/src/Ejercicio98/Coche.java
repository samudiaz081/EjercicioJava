
package Ejercicio98;


public class Coche extends Vehiculo {
    int velocidad;
    int cilindrada;

    public Coche(int velocidad, int cilindrada, String color, int ruedas) {
        super(color, ruedas);
        this.velocidad = velocidad;
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        String res;
        res = super.toString();
        res += " la velocidad es de "+ this.velocidad + " y su cilindrada de  " + this.cilindrada;
         return res;
    }
    
    
    
    
    
    
    
    
}


package Ejercicio98;


public class Camioneta extends Coche {
    int carga;

    public Camioneta(int carga, int velocidad, int cilindrada, String color, int ruedas) {
        super(velocidad, cilindrada, color, ruedas);
        this.carga = carga;
    }

    @Override
    public String toString() {
        String res;
        res = super.toString();
        res += " Su carga es de " + this.carga ;
        return res;
    }
    
    
}

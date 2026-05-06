
package Ejercicio98;


public class Bicicleta extends Vehiculo{
    String tipo;

    public Bicicleta(String tipo, String color, int ruedas) {
        super(color, ruedas);
        this.tipo = tipo;
    }

    
    public void tocarTimbre(){
        System.out.print("RING RING");
    
    }
    
    
    @Override
    public String toString() {
        String res = super.toString();
        res += " es de tipo " + this.tipo;
        return res;
    }
    
    
    
    
}

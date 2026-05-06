
package Ejercicio98;


public class Vehiculo {
    protected String color;
    protected int ruedas;
    
    
    public Vehiculo(String color, int ruedas){
        this.color = color;
        this.ruedas = ruedas;
        
    
    }

    @Override
    public String toString() {
        String res =  " \n El color del Vehiculo es: "+this.color+ " y tiene "+ this.ruedas+ " ruedas "; 
        
        return res;
    }
    
    
    
    
    
    
    
}

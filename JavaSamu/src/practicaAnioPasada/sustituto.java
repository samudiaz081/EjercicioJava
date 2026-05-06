/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaAnioPasada;

/**
 *
 * @author Samu
 */
public  abstract class sustituto extends mestizo{
 
    String zonaAsignada;

    public sustituto(String zonaAsignada, double quincy, String nombre, String origen, int edad, zanpakuto espada) {
        super(quincy, nombre, origen, edad, espada);
        this.zonaAsignada = zonaAsignada;
    }
        
    
    
    
    public void vigilar(){
    
        System.out.print(this.nombre + "sustituto vigila" + this.zonaAsignada);
    
}

    
   
    public String toString() {
        return super.toString() + "Shinigami sustituto" + zanpakuto.class.toString();
    }
    
    
    
}

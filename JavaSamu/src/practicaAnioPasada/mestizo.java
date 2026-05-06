
package practicaAnioPasada;


public abstract class mestizo extends Shinigami {
 double hollow;
 double quincy;

    public mestizo(double quincy, String nombre, String origen, int edad, zanpakuto espada) {
        super(nombre, origen, edad, espada);
        this.hollow = (int) (Math.random()*(50-10+1)+10);
        this.quincy = 50 - this.hollow;
    }
 
 
 
 
 
 
}

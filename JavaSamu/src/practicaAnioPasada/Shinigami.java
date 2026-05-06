package practicaAnioPasada;

public abstract class Shinigami {

    protected String nombre, origen;
    protected int edad;
    private zanpakuto espada;
    protected double vida, poder;

    public Shinigami(String nombre, String origen, int edad, zanpakuto espada) {
        this.nombre = nombre;
        this.origen = origen;
        this.edad = edad;
        this.espada = espada;
        this.vida = 1500;
        this.poder = (int) (Math.random() * (50 - 5 + 1) + 5);
    }

    public zanpakuto getEspada() {
        return espada;
    }
    
    public abstract void invocarBankai();

    public abstract void pelear();

    @Override
    public String toString() {
        return this.nombre+ "[vida: " + this.vida +", poder:"+ poder+"]";
    }

}

package practicaAnioPasada;

public class zanpakuto {

    private String nombre;
    private double anchura;
    // false sera shikai y banaki true
    private boolean estado;
    //
    private double ataque;
    private double resistencia;

    //auxiliares
    double atq;
    double resist;

    public zanpakuto(String nombre, double anchura) {
        this.nombre = nombre;
        this.anchura = anchura;
        this.ataque = (Math.random() * (25 - 2 + 1) + 2);
        this.resistencia = (Math.random() * (150 - 150 + 1) + 150);
        this.estado = false;
        this.atq = this.ataque;
        this.resist = this.resistencia;
    }

    public void bankai(double mult1, double mult2) {
        this.ataque *= mult1;
        this.resistencia *= mult2;
        this.estado = true;
    }

    public void shikai() {
        this.ataque = this.atq;
        this.resistencia = this.resist;
        this.estado = false;
    }

    public double getAtaque() {
        return ataque;
    }

    public double getResistencia() {
        return resistencia;
    }

    public void setAtaque(double ataque) {
        this.ataque = ataque;
    }

    public void setResistencia(double resistencia) {
        this.resistencia = resistencia;
    }
    
    public zanpakuto(double ataque, double resistencia) {
        this.ataque = ataque;
        this.resistencia = resistencia;
    }

   
    
    
    @Override
    public String toString() {
        
        String res = this.nombre +"[atq: "+ this.ataque + ", res: " + this.resistencia+"] "+ this.estado; 
        return res;
                }
    
}

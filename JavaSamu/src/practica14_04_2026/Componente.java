package practica14_04_2026;

public class Componente {

    private String nombre;
    private String tipo;
    private double consumo;

    public Componente(String nombre, String tipo, double consumo) {
        this.nombre = nombre;

        if (!nombre.equals("CPU") && !nombre.equals("RAM") && !nombre.equals("SSD") && !nombre.equals("GPU") && !nombre.equals("PSU")) {
            this.tipo = "OTRO";
        } else {
            this.tipo = tipo;
        }
        this.consumo = consumo;

    }
    
    public Componente(){
        this.nombre = "Desconocido";
        this.tipo = "OTRO";
        this.consumo = 100.0;
    
    }

    @Override
    public String toString() {
        String info = "Componente:"+ this.nombre + " Tipo: "+ this.tipo +" Consumo:"+this.consumo +"W";
        
        
        return info;
                
    }

    
}

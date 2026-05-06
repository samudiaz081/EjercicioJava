package practica14_04_2026;

public class habilidad {
    //Ponemos los atributos de la clase

    private String nombre;
    private char rango;
    private int coste_mana;
    private String tipo;

    //Haremos el constructor principal
    public habilidad(String nombre, int coste_mana, char rango, String tipo) {
        this.nombre = nombre;
        this.coste_mana = coste_mana;
        // Estos son los rangos de las habilidades

        if (rango != 'a' && rango != 'b' && rango != 'c' && rango != 'd' && rango != 'e') {
            this.rango = 'f';
        } else {
            this.rango = rango;
        }

        //Tipo de habilidad 
        if (!tipo.equals("Ataque") && !tipo.equals("Defensa") && !tipo.equals("Soporte") && !tipo.equals("Invocacion")) {
            this.tipo = "Soporte";
        } else {
            this.tipo = tipo;
        }

    }

    public habilidad(String nombre, int coste_mana) {
        this.nombre = nombre;
        this.coste_mana = coste_mana;
        this.rango = 'F';
        this.tipo = "Soporte";

    }

    public String getNombre() {
        return nombre;
    }
    
    public int getCoste_mana() {
        return coste_mana;
    }
    
    

    @Override
    public String toString() {
        String info = "Tecnica: " + this.nombre + " Tipo: " + this.tipo + " Rango: " + this.rango + "/n"
                + " Consume " + this.coste_mana + " puntos de mana. ";

        return info;
    }

}

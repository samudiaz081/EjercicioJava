package ejercicio103;

public class partitura extends notaMusical {

    String nombre;
    private notaMusical[] lista;
    String autor;

    public partitura(String nombrePartitura, String autor, String nombre, double duracion) {
        super(nombre, duracion);
        this.nombre = nombrePartitura;
        this.lista = new notaMusical[100];
        this.autor = autor;
    }

    public int numNotas() {
        int numeroNotas = -1;

        do {
            numeroNotas++;

        } while (this.lista[numeroNotas] != null && numeroNotas < 100);
        numeroNotas -= 1;
        if (numeroNotas < 0) {
            numeroNotas = 0;

        }

        return numeroNotas;
    }

    public boolean addNota(notaMusical nueva) {
        boolean v = false;

        int numeroNotas = 0;

        do {
            if (this.lista[numeroNotas] == null) {
                this.lista[numeroNotas] = nueva;

                v = true;
            }

            numeroNotas++;

        } while (!v && numeroNotas < 100);

        return v;
    }
  
}

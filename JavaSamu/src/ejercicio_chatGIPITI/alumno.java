package ejercicio_chatGIPITI;

public class alumno {

    private String nombre;
    private int edad;
    private double notaMedia;
    private String[] asignaturas;

    public alumno(String name, int age, double averageGrade, int subjets) {

        this.nombre = name;
        this.edad = age;
        this.notaMedia = averageGrade;
        this.asignaturas = new String[subjets];

        for (int i = 0; i < asignaturas.length; i++) {
            asignaturas[i] = "Sin asignar";
        }
    }

    public alumno(String name, int age, int subjets) {

        this.nombre = name;
        this.edad = age;
        this.notaMedia = 0.0;
        this.asignaturas = new String[subjets];

        for (int i = 0; i < asignaturas.length; i++) {
            asignaturas[i] = "Sin asignar";
        }
    }

    public alumno(alumno copia) {

        this.nombre = copia.nombre;
        this.edad = copia.edad;
        this.notaMedia = copia.notaMedia;
        //this.asignaturas = copia.asignaturas;
        this.asignaturas = new String[copia.asignaturas.length];
        for (int i = 0; i < copia.asignaturas.length; i++) {
            this.asignaturas[i] = copia.asignaturas[i];
        }

    }

    //Apartado C
    //GET
    public String getNombre() {
        return this.nombre;
    }

    public double getNotaMedia() {
        return this.notaMedia;

    }

    public String[] getAsignaturas() {
        return this.asignaturas;

    }

    //SET
    public void setEdad(int aux) {
        this.edad = aux;
    }

    public void setNotaMedia(double aux) {
        this.notaMedia = aux;
    }

    //Apartado D
    public void asignarAsignatura(int posicion, String nombreAsignatura) {
        if (posicion >= 0 && posicion <= asignaturas.length) {
            this.asignaturas[posicion] = nombreAsignatura;
        } else {
            System.out.println("ERROR");
        }
    }

    public void asignarAsignatura(String nombreAsignatura) {

        int contador = 0;
        boolean sustituir = false;

        do {
            if (asignaturas[contador].equals("Sin asignar")) {
                asignaturas[contador] = nombreAsignatura;
                sustituir = true;
            }
            contador++;

        } while (sustituir || contador > asignaturas.length);

        if (!sustituir) {
            System.out.println("ERROR no hay sitios libres");
        }
    }

    public boolean borrarAsignatura(String nombreAsignatura) {

        boolean cambiado = false;
        int contador = 0;
        do {
            if (asignaturas[contador].equals(nombreAsignatura)) {
                asignaturas[contador] = "Sin asignar";
                cambiado = true;
            }
            contador++;

        } while (!cambiado && contador > asignaturas.length);

        return cambiado;

    }

    public boolean borrarAsignatura(int posicion) {

        boolean cambiado = false;

        if (posicion >= 0 && posicion <= this.asignaturas.length) {
            this.asignaturas[posicion] = "Sin asignar";
            cambiado = true;
        }

        return cambiado;

    }

    public void limpiarAsignaturas() {
        for (int i = 0; i < asignaturas.length; i++) {
            asignaturas[i] = "Sin asignar";
        }
    }

    
    @Override
    public String toString() {
        String parrafo = "Nombre: " + this.nombre + "\n" + "Edad: " + this.edad + "\n" + "Nota media: " + this.notaMedia + "\n";
        for (int i = 0; i < asignaturas.length; i++) {
            if (!asignaturas[i].equals("Sin asignar")) {
                parrafo += asignaturas[i] + "\n";
            }
        }

        return parrafo;
    }

}

package ejercicio80;

public class estudiante {

    /*DEBEMOS SABER NOMBRE APELLIDO Y CALIFICACIONES LISTA*/
    String nombreCompleto;
    int[] notas;
    public estudiante(String nombre, String apellido, int longitud) {

        this.nombreCompleto = nombre + "" + apellido;
        this.notas = new int[longitud]; 
        
        for (int i = 0; longitud < 10; i++) {
            notas[i] = -1;
        }
    }

    public void crearlista(){
     
    }
}

package practicaSegundoTrimestre;

import java.util.ArrayList;

public class PlayList {

    private String nombrePlaylist;
    private ArrayList<String> cancion;

    //Normalmente en una playlist en los reproductores suelen ser listas ordenadas en las cuales va de menor a mayor en orden,
    //creo que usar un ArrayList es lo mas intuitivo.Si usaramos mas datos quizas si que usaria un mapa para buscar atraves de al cacion
    //y ver el artista o el compositor o otros datos pero como el ejercicio no lo pide he optado por esta.
    public PlayList(String nombrePlaylist) {
        this.nombrePlaylist = nombrePlaylist;
        this.cancion = new ArrayList<>();
    }

    public boolean aniadirCancion(String titulo) {
        boolean conseguido = false;
        cancion.add(titulo);

        if (cancion.contains(titulo)) {
            conseguido = true;
        }

        return conseguido;
    }

    public void mostrarCancion() {
        int i = 0;
        for (String string : cancion) {
            System.out.println(cancion.get(i));
            i++;

        }

    }

    public void mostrarCancion(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            System.out.println(cancion.get(i));
        }

    }

    public boolean buscarCancion(String titulo) {
        boolean encontrado = false;

        if (cancion.contains(titulo)) {
            encontrado = true;
        }

        return encontrado;
    }

}

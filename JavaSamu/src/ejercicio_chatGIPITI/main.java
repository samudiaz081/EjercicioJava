package ejercicio_chatGIPITI;

public class main {

    public static void main(String[] args) {
        alumno a1 = new alumno("Laura", 20, 7.5, 4);

        a1.asignarAsignatura(0, "Programacion");
        a1.asignarAsignatura(1, "Base de Datos");
        a1.asignarAsignatura(2, "Entornos de Desarrollo");
        a1.asignarAsignatura(3, "Lenguajes de Marcas");

        alumno a2 = new alumno("Carlos", 18, 3);
        a2.asignarAsignatura(0, "Programacion");
        a2.asignarAsignatura(1, "Sistemas informaticos");

        a2.setNotaMedia(6.2);

        alumno a3 = new alumno(a1);
        a3.asignarAsignatura(1, "Acceso a Datos");

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);

    }

}

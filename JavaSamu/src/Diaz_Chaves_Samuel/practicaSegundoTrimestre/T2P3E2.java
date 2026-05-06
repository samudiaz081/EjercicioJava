package practicaSegundoTrimestre;

public class T2P3E2 {

    public static void main(String[] args) {

        PlayList rock = new PlayList("rock");

        rock.aniadirCancion("Unforgiven II");
        rock.aniadirCancion("El hombre de hielo");
        rock.aniadirCancion("Paradise");
        rock.aniadirCancion("Lost");
        rock.aniadirCancion("Rollin´");
        rock.aniadirCancion("Numb");
        rock.mostrarCancion(3);

        rock.mostrarCancion();

        if (rock.buscarCancion("Smile")) {

            System.out.println("Esta en la playlist");

        } else {

            System.out.println("No esta en la playlist");

        }

        if (rock.buscarCancion("Lost")) {

            System.out.println("Esta en la playlist");

        } else {

            System.out.println("No esta en la playlist");

        }

    }

}

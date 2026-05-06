package ejercicio75;

import java.util.Scanner;

public class Persona {

    Scanner scr = new Scanner(System.in);

    String nombre;
    int edad;
    char sexo;
    String pais;

    public Persona(String nombre, int edad, char sexo, String pais) {
        this.nombre = nombre;

        this.edad = edad;
        while (edad < 0) {
            System.out.print("Dame una edad que sea mayor que 0");
            this.edad = scr.nextInt();
        }
        while (sexo != 'm' && sexo != 'f') {
            System.out.print("No es un valor valido, prueba a introducirlo de nuevo");
            String entrada = scr.nextLine();
            this.edad = entrada.charAt(0);
        }

        while (!pais.equals("España") && !pais.equals("Bulgaria") && !pais.equals("Colombia") && !pais.equals("Venezuela")) {
            System.out.print("Este pais no esta en la lista");
            this.pais = scr.nextLine();
        }
        this.pais = pais;

        //Nose como se podria hacer con un SWITCH porque al fallar y irse al default nose como pedirle algo
        /*switch (pais) {
            case "España":
                this.pais = "España";
                break;
            case "Bulgaria":
                this.pais = "Bulgaria";
                break;
            case "Colombia":
                this.pais = "Colombia";
                break;
            case "Venezuela":
                this.pais = "Venezuela";
                break;
            
            default:
                System.out.print("Error");
        }*/
    }

    public String saludar() {
        String saludar = "Hola! Me llamo" + this.nombre + "y soy de " + this.pais;
        return saludar;

    }

    public void mostrarDatos() {
        String datos = "\n";
        datos += "Nombre : "  +this.nombre+"\n";
        datos += "Edad : "+ this.edad+ "\n" ;
        datos += "Sexo : " + this.sexo +"\n";
        datos += "Pais : " + this.pais +"\n";
        System.out.print(datos); 
    }
    
    public boolean esMayorEdad(){
    boolean mayor = false; 
    if (this.edad>=18){
        mayor = true;
    }
    return mayor;
    }
    
    public String toString() {
        String datos = "\n";
        datos += "Nombre : "  +this.nombre+"\n";
        datos += "Edad : "+ this.edad+ "\n" ;
        datos += "Sexo : " + this.sexo +"\n";
        datos += "Pais : " + this.pais +"\n";
        return datos; 
    }

}

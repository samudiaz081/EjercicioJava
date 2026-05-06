package practica14_04_2026;

import java.util.ArrayList;

public class Ordenador {

    private String marca;
    private String modelo;
    private ArrayList<Componente> componentes;

    public Ordenador(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;

        this.componentes = new ArrayList<>();
    }

    public Ordenador(String marca, String modelo, int n) {
        this.marca = marca;
        this.modelo = modelo;

        this.componentes = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            Componente desconocido = new Componente("Desconocido", "OTRO", Math.random() * (125 * 15));
            componentes.add(desconocido);

        }

    }

    public void aniadirComponente(Componente e) {
        componentes.add(e);
    }

    public void aniadirComponente(String nombre, String tipo, double consumo) {
        Componente componente = new Componente(nombre, tipo, consumo);
        componentes.add(componente);

    }

    @Override
    public String toString() {
        String info = this.marca+ "-" +this.modelo +" /n Componentes ";
        for (int i = 0; i < componentes.size(); i++) {
            info += componentes;
        }
          
        return info;
    }
    
    
    

}

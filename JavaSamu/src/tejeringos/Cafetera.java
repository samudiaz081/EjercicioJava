package tejeringos;

public class Cafetera {

    int capacidadMaxima;
    int capacidadActual;

    public Cafetera() {
        this.capacidadMaxima = 1000;
        this.capacidadActual = 0;

    }

    public void echarCafe(int cantidadCafe) {
        this.capacidadActual += cantidadCafe;
        if (this.capacidadActual > this.capacidadMaxima) {
            int resto = this.capacidadActual - this.capacidadMaxima;
            this.capacidadActual = this.capacidadMaxima;
            System.out.print("Se ha desechado" + resto);
        }

    }

    public void llenarCafetetera() {
        this.capacidadActual = this.capacidadMaxima;

    }

    public void vaciarCafetera() {
        this.capacidadActual -= this.capacidadActual;
    }

    public void servirTaza(int cantidadTaza) {
        if (this.capacidadActual - cantidadTaza > 0) {
            this.capacidadActual -= cantidadTaza;
        } else {
            System.out.print("No hay suficiente cafe");
        }
    }
    
    public void cantidadCafe(){
        System.out.print("Queda "+capacidadActual+" granos de cafe");
        
    }
    
    public String toString(){
        String res = "";
        res += "La cafetera tiene : "+ this.capacidadActual ;
        res += "la cafetera tiene una capacidad maxima de: "+ this.capacidadMaxima;
        
        return res;
    }
}

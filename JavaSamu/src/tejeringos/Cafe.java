package tejeringos;

public class Cafe {

    public static void main(String[] args) {

        Cafetera nespreso = new Cafetera();
        nespreso.llenarCafetetera();
        for (int i = 0; i < 7; i++) {
            nespreso.servirTaza(10);
            nespreso.servirTaza(10);
            nespreso.servirTaza(10);
            nespreso.servirTaza(10);
            nespreso.servirTaza(10);
            nespreso.servirTaza(10);
            nespreso.servirTaza(10);
        }

        nespreso.vaciarCafetera();
        nespreso.servirTaza(10);
        for (int i = 0; i < 10; i++) {
            nespreso.echarCafe((int) Math.random()*(100 - 10 + 1) + 10);

        }
        System.out.println(nespreso);
    }

}

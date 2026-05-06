package ejercicio79;

public class Urna {

    private char color;
    private int bolasN;
    private int bolasB;

    public Urna(int bolasB, int bolasN) {
        this.bolasB = bolasB;
        this.bolasN = bolasN;

    }

    public String consultarBolas() {

        String total = "El total de bolas es:" + this.bolasB + this.bolasN;
        return total;
    }

    public char extraer() {
        int total = this.bolasB + this.bolasN;

        int aleatoria = (int) (Math.random() * (total - 1) + 1);

        if (aleatoria <= bolasB) {
            this.color = 'b';

            return this.color;
        } else {
            color = 'n';
            return this.color;
        }

    }
    
    public void introducirBola(String color ){
        if( color.equals('b')){
            this.bolasB++;
        
        }else{
            this.bolasN++;
        }
    
    }

}

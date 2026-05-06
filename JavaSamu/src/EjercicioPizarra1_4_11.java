
public class EjercicioPizarra1_4_11 {

   
    public static void main(String[] args) {

        int [] num ={44, 86, 32, 19};
        int mayor = 0;
        int menor = 100000000;
        
        for (int i = 0; i < num.length; i++) {
            if (num[i]<mayor) {
                mayor = num[i];
            }
            if (num[i]<menor) {
                menor = num[i];
            }                   
        }
        
        
         System.out.println(menor-mayor);

    }
    
}

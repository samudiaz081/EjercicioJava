
public class Ejercicio64 {

         
    public static void main(String[] args) {
        
        int [][] matriz = new int[4][4];
        int mayor = Integer.MIN_VALUE;
        
        double media = 0.0;
                
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int)(Math.random()*(50-1+1)+1);
            }
            
        }
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(i==j){
                    if(matriz[i][j]>mayor)
                mayor = matriz[i][j];
                media += matriz[i][j];

                }
             
            }
            
            
        }
        media = media / matriz.length;
        System.out.println(media);
        
    }
    
}

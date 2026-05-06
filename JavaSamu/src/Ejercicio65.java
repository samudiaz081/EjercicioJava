

public class Ejercicio65 {

    
    public static void main(String[] args) {

        int [][] matriz = {{2,4,1,3},{4,2,4,1},{1,4,2,4},{3,1,4,2}};
        boolean simetricaFila = true;
        boolean simetricaPosi = true;
        for (int i = 0; i < matriz.length; i++) {
            
            for (int j = 0; j < matriz[i].length; j++) {
                if(simetricaFila != false && matriz.length==matriz[j].length ){
                    simetricaFila = true;
                        }
                else{
                    simetricaFila = false;
                    }
            }
        }
        for(int i = 0; i< matriz.length;i++){
            for (int j = 0; j < matriz[i].length; j++) {
                if(simetricaPosi != false && matriz[i][j]== matriz[j][i]){
                            simetricaPosi = true;

                }
                else{
                    simetricaPosi = false;
                }
            }
        }
        if(simetricaPosi && simetricaFila){
            System.out.println("Es simetrica perfecta");
        }
        else{
            System.out.println("No es simetrica perfecta");     
        }
        
    }
}

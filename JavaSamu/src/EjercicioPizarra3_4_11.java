
public class EjercicioPizarra3_4_11 {

   
    public static void main(String[] args) {

        int[] array = {4,7,4,13};
       
        int contadorimpar= 0;
        int contadorpar =0;
        
        for (int i = 0; i < array.length; i++) {
            if(i%2!=0){
                if (array[i]%2!=0) {
                    contadorimpar++;
                }
               
               
            }
            else{
               
                if (array[i]%2==0) {                  
                    contadorpar++;
                    
                }
            }
            
        }
        if(contadorimpar == array.length/2 && contadorpar == array.length/2){
            System.err.println("Si son especiales");
        }
        else{
            System.err.println("No es especial");
        }
    }
    
}

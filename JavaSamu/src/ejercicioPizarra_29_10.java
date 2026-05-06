
public class ejercicioPizarra_29_10 {

   
    public static void main(String[] args) {
        
        int [] lista = new int [12];
        int sumMedia = 0;
        for(int i = 0; i< lista.length; i++){
        
            
            lista[i] = (int)(Math.random()*(50-5+1)+5);
        
        
        }
        for (int i = 0; i < lista.length; i++) {
            sumMedia += lista[i];
            
        }
        System.out.println("La suma de todos es: "+ sumMedia);
        System.out.println("La media de todos es:"+ sumMedia / lista.length );
        
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i]);
            if(i< (lista.length-1))
                System.out.print(", ");
        }
        
        
    }
    
}

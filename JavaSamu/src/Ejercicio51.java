
public class Ejercicio51 {

 
    public static void main(String[] args) {

        int [] cajon = new int [100];
        int mayor=1;
        int posicion = 0;
        for(int i = 0; i< cajon.length; i++){
        
            
         
            cajon[i] = (int)(Math.random()*(100-1+1)+1);
        
        }
        
        
        for (int i = 0; i < cajon.length; i++) {
            if (cajon[i]%5 ==0){
                System.out.println(cajon[i]+" es multiplo de 5 ");
            }
            if(cajon[i]%2==0){
                System.out.println( cajon[i]+ " es divisible entre 2");
            }
            if(cajon[i]>mayor){
                
            mayor = cajon[i];
            posicion = i;
            }
        }
        System.out.println("El numero mayor es: "+ mayor+" que se encuentra en el cajon "+posicion);
        
    }
    
}

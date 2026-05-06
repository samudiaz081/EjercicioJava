
public class Ejercicio53 {

    
    public static void main(String[] args) {
      
        
        
        int [] uno = new int[5];
        int [] dos = new int [5];
        
         for(int i = 0; i< uno.length; i++){
        
            
            uno[i] = (int)(Math.random()*(10-5+1)+5);
            dos[i] = (int)(Math.random()*(10-5+1)+5);
        
        }
         
        int i = 0;
         while(i<uno.length){
             
             if(uno[i]==dos[i]){
                 System.out.println("En el cajon "+i+" son iguales");
             }
             i++;
         }
          
              
              
            
            
        }
         
    }
    


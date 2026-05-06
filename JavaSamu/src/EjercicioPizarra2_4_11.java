
public class EjercicioPizarra2_4_11 {


    public static void main(String[] args) {

        int [] pepe ={1,2,3,4,5,6,7,8,9,10};
        int [] nico = new int [pepe.length];      
        String lista =""+pepe[0]+" ";
        
        for (int i = 0; i < pepe.length; i++) {
            if(pepe[i]%2==0){
            nico[i] = pepe[i];
            lista += nico[i] +",";
            }
           
        }
         System.out.println(lista);


    }
    
}

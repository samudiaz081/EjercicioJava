
public class preincrementoYPostcremento {

    
    public static void main(String[] args) {
        
        int a = 0;
    
        int [] cajas = new int [10];
        for (int i = 0; i < cajas.length; i++ ){
            cajas[i] = ++a;
            System.out.print(cajas[i]+" ");
        }
        System.out.println(a);
    }
    
}

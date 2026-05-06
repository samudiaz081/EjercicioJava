
package practicaAnioPasada;

public abstract class puro extends Shinigami{
    int pertenece;
    public puro(int num, String nombre, String origen, int edad, zanpakuto espada ) {
        super(nombre, origen, edad, espada);
        if(num > 0 && num < 14){
            this.pertenece= num;
        
        }else{
        this.pertenece = (int) (Math.random()*(13-1+1)+1);
        }        
    }
    
    
    public void shunpo(){
        System.out.println(this.nombre+ " se ha desplazado usando shunpo"  );
    
    }
    
    
    
    
}

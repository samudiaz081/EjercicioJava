

public class ejercicioPizarra1_10_11 {

   
    public static void main(String[] args) {
        boolean[][] luces = new boolean [8][8];
        
        for (int i = 0; i < luces.length; i++) {
            for (int k = 0; k < luces[i].length; k++) {
                int ale = (int)(Math.random()*2);
                luces[i][k] = false;
                if(ale==1){
                luces[i][k]=true;                }
            }
        }
        int contpunt=0;
        int conta = 0;
        for (int i = 0; i <luces.length; i++) {
            for (int k = 0; k < luces[i].length; k++) {
                if(luces[i][k]){
                    conta += 1;
                    System.out.print("*");
                }
                else{
                     contpunt += 1; 
                    System.out.print(".");
                }
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Hay "+ conta +" asteriscos");
        System.out.println("Hay "+contpunt+" puntos");
    }
    
}

import java.util.Scanner;
public class EjercicioPizarraPiedraPapelTijera {

    
    public static void main(String[] args) {
      Scanner scr = new Scanner(System.in);
      
      
      String op = scr.nextLine();
      
      int maq = (int)(Math.random()*(3-1+1)-1);      
      String maquina="";
      
      switch(maq){
              case 1:
              maquina = "Piedra";
              break;
              case 2:
              maquina = "Papel";
              break;
              
              case 3:
              maquina = "Tijeras";
              break;
    }      
      System.out.println("La maquina ha sacado "+ maquina);
            String res = maquina + op;

    
      switch(res){
          case "PiedraPapel":
              System.out.println("Has ganado");
              break;
          case "PapelPapel":
              System.out.println("Empate");
              break;
          case "TijerasPapel":
              System.out.println("Has perdido");
              break;
              
      
      
      
      
      }

    }
    
}

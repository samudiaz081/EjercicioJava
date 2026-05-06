import java.util.Scanner;
public class elRoboDeLasPracticas {


    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        
        char[][] tablero = new char [8][8];
        char Samuel = 'S';
        char Presi = 'A';
        char Practica = 'P';
        char DeLos = 'C';
        
        boolean puerta = false;
        char Salida = 'E';
        
        int fila = 0;
        int columna = 0;
        int filaA= 0;
        int columnaA = 0;
        int filaP = 0;
        int columnaP= 0;
        
        //Creo el tablero, lo pongo y lo pongo "vacio"
        char casillaVacia = '.';
        for (int i = 0; i < tablero.length; i++) {
            for(int j = 0; j < tablero[i].length; j++){
                tablero[i][j] = casillaVacia;
            }
        }
        int filaC = 4;
        int columnaC = 4;
        
        tablero[4][4] = DeLos;
                
        do{
            filaP = (int)(Math.random()*(7-0+1)-0);
            columnaP = (int)(Math.random()*(7-0+1)-0);
        }while(tablero[fila][columna]!= casillaVacia);
        tablero[filaP][columnaP]= Practica;
        
        
        
        
        tablero[0][0] = Samuel;
        tablero[7][7] = Salida;
        for (int i = 0; i < tablero.length; i++) {
            for(int j = 0; j < tablero[i].length; j++){
                System.out.print(tablero[i][j]);
                
            }
            System.out.println("");
        }
        
        int movimientoC = 0;
             
        
        char movimiento ='a';
        fila = 0;
        columna = 0;
        
        do{
            System.out.println("Donde te quieres mover?");
            
            for (int i = 0; i < tablero.length; i++) {
            for(int j = 0; j < tablero[i].length; j++){
                System.out.print(tablero[i][j]);
                
                
                }
            System.out.println("");
            
            }
            
            movimiento = scr.next().charAt(0);
            movimientoC = (int)(Math.random()*4);
            
            switch(movimientoC){
                case 1:
                    if(filaC>0){
                        tablero[filaC][columnaC] = casillaVacia;
                        tablero[filaC-1][columnaC] = DeLos;
                        filaC = filaC -1;
                    }
                    
                    else{
                        System.out.println(" ");
                    }
                    break;
                case 2:
                    if(filaC<7){
                        tablero[filaC][columnaC] = casillaVacia;
                        tablero[filaC + 1][columnaC] = DeLos;
                        filaC = filaC +1;
                    }
                    else{
                        System.out.println(" ");       
                    }
                    break;
                case 3:
                    if(columnaC<7){
                        tablero[filaC][columnaC]= casillaVacia;
                        tablero[filaC][columnaC+1]= DeLos;
                        columnaC = columnaC +1;
                    }
                    else{
                     System.out.println(" ");
                    }
                    break;
                case 4:
                    if(columnaC>0){
                        tablero[filaC][columnaC]= casillaVacia;
                        tablero[filaC][columnaC-1]= DeLos;
                        columnaC = columnaC-1;
                    }else{
                        System.out.println("");
                    }
                    break;
            
            
            
            
            
            }
            
            switch (movimiento) {
                case 'w':
                    if(fila>0){
                        tablero[fila][columna] = casillaVacia;
                        tablero[fila-1][columna] = Samuel;
                        fila = fila -1;}
                    else{
                        System.out.println("No puedes subir mas ");
                    }
                    break;
                    
                case 's':
                    if(fila<7){
                        tablero[fila][columna] = casillaVacia;
                        tablero[fila + 1][columna] = Samuel;
                        fila = fila +1;
                    }
                    else{
                        System.out.println("No puedes bajar mas");       
                    }
                    break;
                    
                case 'd':
                    if(columna<7){
                        tablero[fila][columna]= casillaVacia;
                        tablero[fila][columna+1]= Samuel;
                        columna = columna +1;
                    }
                    else{
                        System.out.println("No puede ir mas en esta direccion");
                    }
                    break;
                case 'a':
                    if(columna>0){
                        tablero[fila][columna]= casillaVacia;
                        tablero[fila][columna-1]= Samuel;
                        columna = columna-1;
                    }
                    else{
                        System.out.println("No puedes ir mas en esta direccion");
                    }
                    break;
                default:
                   System.out.print("No es la accion esperada");
            }
            if(fila==filaC && columna == columnaC){
            System.out.print("Te han matado");
               tablero[7][7]= Salida;
               tablero[0][0]= Samuel;
               tablero[4][4]= DeLos;
               filaC= 4;
               columnaC= 4;        
               fila = 0;
               columna = 0;
                
            }
            if(tablero[fila][columna]== tablero[filaP][columnaP]){
               puerta =true;
            }
            
            if(fila ==7 && columna == 7 && !puerta ){
               System.out.print("Tienes que robar las practicas antes de salir, intentalo de nuevo");
               tablero[7][7]= Salida;
               tablero[0][0]= Samuel;
               fila = 0;
               columna = 0;
                
            }
                
        }while( !puerta || tablero[7][7] != Samuel );
        
        if(fila==filaC && columna == columnaC){
        System.out.print("Has perdido");
        }
   
    }
    

}
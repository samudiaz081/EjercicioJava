import java.util.Scanner;
public class T1P4E3 {


    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        
        
        // Apartado a:
        System.out.print("Apartado A:");
        int N = 0;
        // Pedimos N al usuario, la cual debe de ser mayor que 1 
        System.out.println("Introduce un valor mayor a 1:");
        do {
            N = scr.nextInt();
            if(N<2){
                System.out.println("ERROR!! El numero debe ser mayor a 1 ");
            }
        } while (N<=1);
        
        
        //Apartado b:
        System.out.println("Apartado B:");
        
        //Creamos un array bidimensional el cual va a tener la longitud en ambos sentidos del numero introducido por el usuario
        int [][] matriz = new int [N][N];
        for (int i = 0; i <matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j]= (int) (Math.random()*(20-2+1)+2);
                        
            }
            
        }
        //Apartado c:
        System.out.println("Apartado C:");
        
        //Un bucle para sacar la matriz, por filas y columnas, a base de un if hago que si el numero es menor que 10 se le añada delante un 0, asi siempre va a tener dos crifras
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j]<10) {
                    System.out.print("0"+matriz[i][j]+" ");
                }
                else{
                    System.out.print(matriz[i][j]+" ");
                }
            }
            System.out.println("");
        }
        
        //Apartado d:
        System.out.println("Apartado D:");
        //Creo otra matriz para hacerle una copia
        int [][] copia = new int [matriz.length][matriz.length];
        for (int i = 0; i < copia.length; i++) {
            for (int j = 0; j < copia[i].length; j++) {
                copia[i][j]=matriz[i][j];
                // Si el numero que habia en matriz es mayor a 10 cuando lo pasemos a copia tenemos que sustituirlo por un 9, y eso lo haceoms con un "if"
                if (copia[i][j]>10) {
                    copia[i][j] = 9;
                    System.out.print("0"+copia[i][j]+" ");
                }
                else if (copia[i][j]<10) {
                    System.out.print("0"+copia[i][j]+" ");
                }
                else{
                    System.out.print(copia[i][j]+" ");
                }
                
            }
            System.out.println("");
        }
        //Apartado e:
        //Para multiplicar la diagonal de la matriz lo que tengo que hacer es crear 2 variables y voy a recorrer las 2 arrays y multiplicarlas las diagonales, esos valores 
        // los almaceno en estas 2 variables y posteriormente las multiplico entre ellas para sacar el valor que nos pide el enunciado.
        System.out.println("Apartado e");
        int multimatriz = 1;
        int multicopia = 1;
        for (int i = 0; i < matriz.length; i++) {            
            multimatriz = multimatriz * matriz[i][i];
            multicopia = multicopia * copia[i][i];
            
        }
        int multiplicacion = multicopia * multimatriz;
        System.out.println("La multiplicacion de ambas diagonales principales es: "+ multiplicacion);
        
        //Apartado f:
        System.out.println("Apartado f:");
        
        /*Aqui he creado una variable la cual pido al usuario un numero y con ese declaro el numero  de fila que vamos a intercambiar por otro*/
        int num = 0;
        
        do {  
            System.out.print("Introduzca un numero entre 1 y "+ N+ " :");
            num= scr.nextInt();
            if (num<1 || num>N) {
                System.out.println("ERROR. El numero introducido no esta en el rango indicado.");
            }
        } while (num<1|| num>N);
        
       //Creo un array auxiliar con el cual copiare ahi la matriz, despues la copia la paso a matriz y finalmentre auxiliar a matriz.
        int [] aux = new int [N];
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j <matriz[i].length; j++) {
                aux[j] = matriz[num][j];
                matriz[num][j]= copia[num][j];
                copia[num][j]= aux[j];
            }
        }
          System.out.println("Matriz");
          
        //Por ultimo con dos bucles muestro por pantalla como queda la conversion de ambos arrays  
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
              
                if (matriz[i][j]<10) {
                    System.out.print("0"+matriz[i][j]+" ");
                }
                else{
                    System.out.print(matriz[i][j]+" ");
                }
            }
            System.out.println("");
          
        }
        
        System.out.println("Copia");
        for (int i = 0; i < copia.length; i++) {
            for (int j = 0; j < copia[i].length; j++) {
            if (copia[i][j]<10) {
                    System.out.print("0"+copia[i][j]+" ");
                }
                else{
                    System.out.print(copia[i][j]+" ");
                }
            }
            System.out.println("");
        }
        
    }
    
}

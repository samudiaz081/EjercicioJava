import java.util.Scanner;
public class T1P4E1 {

    
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        //Creo el array
        int [] num = new int [10];
        
        // Hacemos un bucle para rellenar el array con numeros aleatorios entre 5 y 50
        for (int i = 0; i < num.length; i++) {
            num[i] = (int)(Math.random()*(50-5+1)+5); 
        }
        
        //Creamos la variable que va a introducir el usuario
        int numU = 0;
        
        //Mediante un "do" pedimos un numero y nos aseguramos que sea entre 5 y 50
        do {  
            System.out.print("Introduzca un tamaño entre 5 y 50: ");
            numU = scr.nextInt();
            if (numU<5 || numU>50) {
                System.out.println("ERROR. El numero introducido no esta en el rango indicado.");
            }
        } while (numU<5 || numU>50);
        
        
        //Creo un boolean para ver si lo ha encontrado y salirme y un contador para saber la posicion y cuantas vueltas dar
        boolean encontrado = false;
        int cont = 0;
        
        //Creo el "do" con un "if" dentro que lo que hace es comparar el numero que introduce el usuario con el numero del array, usando el numero del contador
        //para llamar al propio numero.
        do {            
            if (numU == num[cont]) {
                /*Si la condicion es verdadera, hago un SOP en el cual sale lo que yo digo + el numero introducido por el usuario
                  y el contador sumandole 1, ademas hacemos que el boolean creado antes "encontrado" sea true y a si pueda salir del bucle ya*/
                 System.out.println("El numero "+ numU +" ESTA EN EL ARRAY y su primera posicion es la "+ cont+1);
                 encontrado = true;
            }
            //El contador para sumar cada vuelta y la posicion en el array recorrido
            cont++;
            //En la condicion del array digo que si en encontrado es falso  y si el contador es menor o igual que 9 se repita
        } while (!encontrado && cont <= 9);
             
      
        // En caso de que no lo encontremos sacaremos por pantalla que no esta el numer introducido
        if (!encontrado) {
            System.out.println("El numero "+numU+" NO ESTA EN EL ARRAY");
        }
        
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]+" ");
        }
        
    }
    
}

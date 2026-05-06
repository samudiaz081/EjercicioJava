import java.util.Scanner;

public class T1P1E2 {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        // Primero voy a declarar las variables que voy a necesitar 
        String lista = " ";
        int num = 0;
        int cont = 0;
        int mayor = 10;
        int menor = 50;
                
        /* Voy a hacer un bucle el cual lo voy  a pedir 7 veces ya que el enunciado nos pide que el usuario nos de 7 
            numeros y si se equivoca tenga que repetir ese y solo ese:*/
                
        System.out.println("Dame un numero");
        //Pedimos el numero
        do {        
            num = scr.nextInt();
            
            //Si el numero no es entre 10 y 50 el incluyendolos este dara error y se saldra por la condicion que tengo en el while
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            //En este if nos aseguramos de que lo que hagamos apartir de aqui sea porque el numero dado es correcto 100%
            
            if(num > 10 && num < 50){
                //En este otro if lo que hacemos es que si es par vamos a sumar el numero dado a la lista para asi completar el apartado C del ejercicio
                if(num %2 == 0){  
                   lista += num +" ";
                }
                //Con el else lo que decimos es: Si no es true en el if quiere decir que es impar por lo que le sumaremos una vuelta al contador 
                else{ 
                cont++;
                        
                }
            //Para saber cual es el numero mayor hacemos una comparacion de num con la variable mayor y si es (true) 
            // se actualizara el valor de mayor.
            if (num > mayor){
                mayor = num;
            }
            //Para saber cual es el numero menor hacemos una comparacion de num con la variable menor y si es (true) 
            // se actualizara el valor de menor.
            if (num < menor){
                menor = num;
            }
            }
         // Como he indicado antes, si el numero dado por el usuario es menor que 10 o mayor de 50 se pedira de nuevo que se introduzca el valor
        } while (num < 10 || num >50);
        
        
        
        
        
        System.out.println("Dame un numero");
        do {        
            num = scr.nextInt();
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            if(num > 10 && num < 50){
                if(num %2 == 0){
                   lista += num +" ";
                }
                else{ 
                cont++;
                        
                }
            if (num > mayor){
                mayor = num;
            }
            if (num < menor){
                menor = num;
            }
            }
           
        } while (num < 10 || num >50);
        System.out.println("Dame un numero");
        do {        
            num = scr.nextInt();
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            if(num > 10 && num < 50){
                if(num %2 == 0){
                   lista += num +" ";
                }
                else{ 
                cont++;
                        
                }
            if (num > mayor){
                mayor = num;
            }
            if (num < menor){
                menor = num;
            }
            }
           
        } while (num < 10 || num >50);
        System.out.println("Dame un numero");
        do {        
            num = scr.nextInt();
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            if(num > 10 && num < 50){
                if(num %2 == 0){
                   lista += num +" ";
                }
                else{ 
                cont++;
                        
                }
            if (num > mayor){
                mayor = num;
            }
            if (num < menor){
                menor = num;
            }
            }
           
        } while (num < 10 || num >50);
        System.out.println("Dame un numero");
        do {        
            num = scr.nextInt();
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            if(num > 10 && num < 50){
                if(num %2 == 0){
                   lista += num +" ";
                }
                else{ 
                cont++;
                        
                }
            if (num > mayor){
                mayor = num;
            }
            if (num < menor){
                menor = num;
            }
            }
           
        } while (num < 10 || num >50);
        System.out.println("Dame un numero");
        do {        
            num = scr.nextInt();
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            if(num > 10 && num < 50){
                if(num %2 == 0){
                   lista += num +" ";
                }
                else{ 
                cont++;
                        
                }
            if (num > mayor){
                mayor = num;
            }
            if (num < menor){
                menor = num;
            }
            }
           
        } while (num < 10 || num >50);
        System.out.println("Dame un numero");
        do {        
            num = scr.nextInt();
            
            if (num < 10 || num >50) {
                System.out.println("ERROR, dame el numero otra vez");
            }
            if(num > 10 && num < 50){
                if(num %2 == 0){
                   lista += num +" ";
                }
                else{ 
                cont++;
                        
                }
            if (num > mayor){
                mayor = num;
            }
            if (num < menor){
                menor = num;
            }
            }
           
        } while (num < 10 || num >50);
     
        System.out.println("El numero mayor es :"+ mayor+ " y el numero menor es: "+menor);
        System.out.println("Hay un total de "+ cont + " numeros impares");
        System.out.println("Los numeros pares son: "+ lista);
        
        
        
        
        
        


    }
    
}

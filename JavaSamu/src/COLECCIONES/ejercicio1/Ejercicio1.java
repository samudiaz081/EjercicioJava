
package COLECCIONES.ejercicio1;

import java.util.ArrayList;
import  java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
         Scanner scr =  new Scanner(System.in);
         ArrayList <Integer> nums = new ArrayList<>();

         System.out.println("Dame un numero");
         
         int tamaño = scr.nextInt();
         
         for (int i = 0; i < tamaño ; i++) {
                      System.out.println("Dame un numero");
                    
                 nums.add((int)scr.nextInt());
             
            
        }
         
         for (int i = 0; i< nums.size(); i++) {
             System.out.println(nums.get(i)+"");
        }

         System.out.println("-------------");
         //PARTE B INTERCAMBIAR PRIMERA POR LA ULTIMA
         
         
         int ultPos = nums.size()-1;
         int aux = nums.get(ultPos);
         nums.set(ultPos, nums.get(0));
         nums.set(0,aux);
         
         
          for (int i = 0; i< nums.size(); i++) {
             System.out.println(nums.get(i)+"");
        }
          
         //PARTE C 
         
         



    }
    
}

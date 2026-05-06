import java.util.Scanner;
public class EjercicioPizarra30_09 {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        int num1 = scr.nextInt();
        int num2 = scr.nextInt();
        int num3 = scr.nextInt();
        if (num1<num2 && num3>num2  && num3>num1) {
            //num3 seria el mayor y num1 el menor 
            System.out.println(num3+" es el mayor y "+num1 +" el menor");
            }
            else if(num3>num2 && num3> num1 && num2<num1){
           //num3 es el mayor   y num2 es el menor      
            System.out.println(num3+" es el mayor y "+num2 +" el menor");
           }
            else if (num1>num2 && num1>num3 && num2>num3){      
            // num1 es el mayor y num3 es el menor          
            System.out.println(num1+" es el mayor y "+num3 +" el menor");                   
        }
            else if (num1 > num3 && num2<num1 && num2 < num3){                 
                //num 1 es el mayor y num2 es el menor                   
                System.out.println(num1+" es el mayor y "+ num2+" el menor");                   
        }                   else if (num2>num1 && num3<num1 && num3<num2) {
                //num2 es el mayor y num3 el menor
                System.out.println(num2+" es el mayor y "+num3 +" el menor");
            }
                    else if (num2>num1 && num1<num3 && num1<num2) {                    
               //num 2 es el mayor y num1 es el menor                   
               System.out.println(num2+" es el mayor y "+num1 +" el menor");                  
            }            else{ System.out.println("error");
                    }
        }    
    }
    
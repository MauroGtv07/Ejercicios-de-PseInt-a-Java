package ejerciciospseintajava;


import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Ejemplo2_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner in = new Scanner (System.in);
        
        Double num1, num2, division;
        
        System.out.println("Ingrese el primer número: ");
        num1 = in.nextDouble();
        System.out.println("Ingrese el segundo número: ");
        num2 = in.nextDouble();
         if (num2 == 0) {
             System.out.println(" ");
             System.out.println("La división entre 0 no se puede hacer."); 
         }else {
             division = num1 / num2;
             System.out.println(" ");
             System.out.println("La division del número " + num1 + " entre el número " + num2 +" es de: " + division);
         }
              
    }
    
}

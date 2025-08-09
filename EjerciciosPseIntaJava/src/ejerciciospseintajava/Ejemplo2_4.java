
package ejerciciospseintajava;


import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Ejemplo2_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner in = new Scanner (System.in);
        
        double num1,num2, resta;
        
        System.out.println("Ingrese el primer número");
        num1 = in.nextDouble();
        System.out.println("Ingrese el segundo número");
        num2 = in.nextDouble();
        
        resta = num1 - num2;
        
        System.out.println("La diferencia entre el número " + num1 + " y el número " + num2 + " es de: " + resta);
        
    }    
}

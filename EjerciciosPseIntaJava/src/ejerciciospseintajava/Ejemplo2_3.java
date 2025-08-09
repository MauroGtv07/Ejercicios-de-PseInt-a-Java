package ejerciciospseintajava;


import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Ejemplo2_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in = new Scanner (System.in);
        
        double num1;
        double num2;
        double suma;
        
        System.out.println("Ingrese el primer número:");
        num1 = in.nextDouble();
        System.out.println("Ingrese el segundo número:");
        num2 = in.nextDouble();
        
        suma = num1 + num2;
        
        System.out.println(" ");
        System.out.println("La suma de los dos número es de: " + suma);
                
            
    }
    
}

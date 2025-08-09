package ejerciciospseintajava;


import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Ejemplo2_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner in = new Scanner (System.in);
        
        double num1, num2, multiplicacion;
        
        System.out.println("Ingrese el primer número: ");
        num1 = in.nextDouble();
        System.out.println("Ingrese el segundo número: ");
        num2 = in.nextDouble();
        
        multiplicacion = num1 * num2;
        
        System.out.println("El producto de número " + num1 + " con el número " + num2 + " es: " + multiplicacion);        
        
    }
    
}

package ejerciciospseintajava;

import java.util.Scanner;


public class Ejemplo2_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
      
       
        Scanner in = new Scanner (System.in);
        
          String nombre;
        char sexo;
        int edad; 
        double salario;
        boolean transporte;
        
        
       // ingreso de datos
        System.out.println("Ingrese su nombre: ");
        nombre = in.next();
        System.out.println("Ingrese su tipo de sexo (H,M): ");
        sexo = in.next().charAt(0);    
        System.out.println("Ingrese su edad: ");
        edad = in.nextInt(); 
        System.out.println("Ingrese su salario: ");
        salario = in.nextDouble();
        System.out.println("Tiene vehiculo (verdadero = true, falso = false: ");
        transporte = in.nextBoolean();
        
        // salida de los datos
        System.out.println(" ");
        System.out.println("Su nombre es: " + nombre);   
        System.out.println("Su tipo de sexo es: " + sexo); 
        System.out.println("Usted tiene: " + edad + " años");       
        System.out.println("Su salario es de: " + salario);
        System.out.println("tiene vehiculo: " + transporte);
        
    }    
}


package ejerciciospseintajava;


import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Ejemplo2_7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in = new Scanner (System.in);
        
        int color1 = 0;
        int color2 = 0;
        String resultado = null;
        
        System.out.println("______MENU______");
        System.out.println("\n1 para amarillo");
        System.out.println("2 para azul");
        System.out.println("3 para rojo");
        
        System.out.println("\nSeleccione el primer color:");
        color1 = in.nextInt();
        System.out.println("Seleccione el segundo color:");
        color2 = in.nextInt();
        
       if ((color1 <= 3 && color1 > 0) && (color2 <= 3 && color2 > 0)) {
            // Proceso2: Se valida si el color seleccionado no es el mismo
            if (color1 != color2) {
                // Proceso3: Se valida si el color es Verde
                if ((color1 == 1 && color2 == 2) || (color2 == 1 && color1 == 2)) {
                    resultado = "Verde";
                }
                // Proceso4: Se valida si el color es Naranja
                if ((color1 == 1 && color2 == 3) || (color2 == 1 && color1 == 3)) {
                    resultado = "Naranja";
                }
                // Proceso5: Se valida si el color es Violeta
                if ((color1 == 2 && color2 == 3) || (color2 == 2 && color1 == 3)) {
                    resultado = "Violeta";
                }
            } else {
                // Proceso6: Se valida si seleccionó solo Amarillo
                if (color1 == 1) {
                    resultado = "Amarillo";
                }
                // Proceso7: Se valida si seleccionó solo Azul
                if (color1 == 2) {
                    resultado = "Azul";
                }
                // Proceso8: Se valida si seleccionó solo Rojo
                if (color1 == 3) {
                    resultado = "Rojo";
                }
                // Proceso9: Se concatena el resultado con una cadena de texto
                resultado = resultado + ". Seleccionó el mismo color.";
            }
            // Salida de Datos
            System.out.println("\nEl color es: " + resultado);
        } else {
            // Salida de Datos
            System.out.println("\nEn el Menú no existe el color");
        }
        System.out.println();
    }
}
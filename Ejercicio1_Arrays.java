import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio1_Arrays {

    public static void main(String[] args) {

        // ============
        // Ejercicio 1.
        // ============

        Scanner entrada = new Scanner(System.in);

        int numeros [][] = new int[5][5];
        int contador = 1;

        for (int i = 0; i < numeros.length; i++)
        {
            for (int j = 0; j < numeros[i].length; j++)
            {
               numeros [i][j] = contador;
               contador++;
            }
        }
        for (int i = 0; i < numeros.length; i++)
        {
            for (int j = 0; j < numeros[i].length; j++)
            {
                System.out.print(numeros[i][j] + ", ");
            }
            System.out.println();
        }


    }
}

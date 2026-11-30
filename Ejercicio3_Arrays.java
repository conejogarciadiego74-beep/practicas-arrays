import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio3_Arrays {

    public static void main(String[] args) {

        // ============
        // Ejercicio 3.
        // ============

        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce la primera dimensión de la matriz (N)");
        int n = entrada.nextInt();
        System.out.println("Introduce la segunda dimensión de la matriz (M)");
        int m = entrada.nextInt();

        int numeros[][] = new int[n][m];

        for (int i = 0; i < numeros.length; i++)
        {
            for (int j = 0; j < numeros[i].length; j++)
            {
                System.out.print("Valor " + i + ", " + j + ": ");
                numeros[i][j] = entrada.nextInt();
            }
        }

        int mayores = 0;
        int menores = 0;
        int iguales = 0;

        for (int i = 0; i < numeros.length; i++)
        {
            for (int j = 0; j < numeros[i].length; j++)
            {
                if (numeros[i][j] > 0)
                {
                    mayores++;
                } else if (numeros[i][j] < 0)
                {
                    menores++;
                } else
                {
                    iguales++;
                }
            }
        }
        System.out.println("Mayores: " + mayores + "\nMenores: " + menores + "\nIguales: " + iguales);


    }
}

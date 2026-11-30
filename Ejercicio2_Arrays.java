import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio2_Arrays {

    public static void main(String[] args) {

        // ============
        // Ejercicio 2.
        // ============

        Scanner entrada = new Scanner(System.in);

        int numeros[][] = new int[10][10];

        for (int i = 0; i < numeros.length; i++)
        {
            int mult = i + 1;//esto avanza en 1 cada vez que se completan 10 multiplicaciones en el otro bucle (una tabla)
            for (int j = 0; j < numeros[i].length; j++)
            {
                numeros[i][j] = mult * (j + 1);//me va aumentando la j del 1 al 10 que se multiplica por el numero determinado por el bucle de fuera
            }
        }

        for (int i = 0; i < numeros.length; i++)//bucle para mostrar por pantalla todos los numeros
        {
            for (int j = 0; j < numeros[i].length; j++)
            {
                System.out.print(numeros [i][j] + ", ");
            }
            System.out.println();
        }

    }
}

import java.util.Scanner;
import java.util.Arrays;
public class Ejercicio4_Arrays {

    public static void main(String[] args) {

        // ============
        // Ejercicio 4.
        // ============

        Scanner entrada = new Scanner(System.in);

        int alumnos = 4;
        int asignaturas = 5;
        double suma = 0;
        double media = 0;

        double notas[][] = new double[alumnos][asignaturas];
        //bucle para que me metan las notas en cada alumno
        for (int i = 0; i < alumnos; i++)
        {
            System.out.println("Notas del Alumno " + (i+1) + ":");
            for (int j = 0; j < asignaturas; j++)
            {
                notas[i][j] = entrada.nextInt();

            }

        }



        for (int i = 0; i < notas.length; i++)
        {
            double minima = notas [i][0];
            double maxima = notas [i][0];
            for (int j = 0; j < notas[i].length; j++)
            {
                double nota = notas [i][j];// para ver las calificaciones de una en una y lo voy a usar para ver cada nota y compararla con la minima o maxima que vaya saliendo (CREO)
                if (nota < minima)
                {
                    minima = nota;
                }if (nota > maxima)
                    {
                        maxima = nota;
                    }
                suma += nota;
            }
            media = suma / asignaturas;
            System.out.println("Alumno " + (i + 1) + " \n   Media: " + media + " \n   Mínima: " + minima + " \n   Máxima: " + maxima);


        }

        //ESTO LO ESTOY USANDO PARA DEBUGGEAR QUITARLO DESPUES
        for (int i = 0; i < notas.length; i++)
        {
            System.out.println("Alumno " +(i + 1));
            for (int j = 0; j < notas[i].length; j++)
            {
               System.out.print(notas[i][j] + ", ");
            }
            System.out.println();
        }






    }
}


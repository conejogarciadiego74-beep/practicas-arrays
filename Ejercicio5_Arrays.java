import java.util.Scanner;
public class Ejercicio5_Arrays {

    public static void main(String[] args) {

        // ============
        // Ejercicio 5.
        // ============

        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce el número de personas");
        int n = entrada.nextInt();

        double datos[][] = new double [n][2];

        for (int i = 0; i < n; i++)
        {
            System.out.println("Persona " + (i+1));
            //género
            int genero = 0;
            System.out.println("0 = Hombre, 1 = Mujer, introduzca el género deseado");
            genero = entrada.nextInt();
            //sueldo
            double sueldo = 0;
            System.out.println("Introduce el sueldo");
            sueldo = entrada.nextDouble();

            datos[i][0] = genero;
            datos[i][1] = sueldo;

        }

        int cont_h = 0;
        int cont_m = 0;
        double suma_h = 0;
        double suma_m = 0;

        for (int i = 0; i < n; i++)
        {
            if (datos[i][0] == 0)
            {
                cont_h ++;
                suma_h += datos[i][1]; //suma si es un hombre
            }else
            {
                cont_m++;
                suma_m += datos[i][1];//suma si es mujer
            }
        }

        double media_h = suma_h / cont_h;
        double media_m = suma_m / cont_m;

        if (cont_h > 0 )//para sólo mostrar en caso de que haya hombres
        {
            System.out.println("Hay " + cont_h + " hombres que cobran una media de: " + media_h + "€" );
        }else
        {
            System.out.println("No hay hombres");
        }

        if (cont_m > 0)//Sólo mostrar en el caso de que haya mujeres
        {
            System.out.println("Hay " + cont_m + " mujeres que cobran una media de: " + media_m + "€");
        }





    }
}

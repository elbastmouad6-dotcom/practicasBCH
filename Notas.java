import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("¿Cuantas notas quieres introducir? ");
        int cantidad = entrada.nextInt();

        int i = 1;
        int aprobados = 0;
        int suspensos = 0;
        double suma = 0;

        while (i <= cantidad) {
            System.out.print("Nota " + i + ": ");
            double nota = entrada.nextDouble();

            while (nota < 0 || nota > 10) {
                System.out.print("Nota " + i + ": ");
                nota = entrada.nextDouble();
            }

            if (nota >= 5) {
                aprobados++;
            } else {
                suspensos++;
            }

            suma += nota;
            i++;
        }

        double media = suma / cantidad;

        System.out.println("Numero de aprobados: " + aprobados);
        System.out.println("Numero de suspensos: " + suspensos);
        System.out.printf("Media de notas: %.2f", media);

        entrada.close();
    }
}

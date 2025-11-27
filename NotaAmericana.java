
import java.util.Scanner;


class NotaAmericana {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);


        System.out.print("Dime tu nota (0 a 100): ");
        int Nota = entrada.nextInt();

        if (Nota < 0 || Nota > 100) {
            System.out.print("Error: la nota debe de ser entre el 0-100 ");
        } else {

            String calificacion;

            if (Nota>=90) {
                calificacion = "A";
            } else if (Nota >=80) {
                calificacion = "B";
            } else if (Nota >=70) {
                calificacion = "C";
            } else if (Nota >= 60) {
                calificacion = "D";
            } else {
                calificacion = "F";
            }

            System.out.print(calificacion);
        
            }
        
        entrada.close();

        
    }
} 
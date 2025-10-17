
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("¿Qué unidad va a ingresar? (horas o segundos): ");
            String opcion = input.next().trim();

            if (opcion.isEmpty()) {
                System.out.println("No ingresaste ninguna opción.");
                return;
            }

            String op = opcion.toLowerCase();  // Convertimos a minúsculas para comparar

            if (op.equals("horas") || op.equals("segundos")) {
                System.out.println("Has elegido la opción: " + op);

                System.out.print("Ingresa el valor en " + op + ": ");
                double valor = input.nextDouble();

                double resultado;

                if (op.equals("horas")) {
                    resultado = convertirHorasASegundos(valor);
                    System.out.println(valor + " horas equivale a " + resultado + " segundos.");
                } else {
                    resultado = convertirSegundosAHoras(valor);
                    System.out.println(valor + " segundos equivale a " + resultado + " horas.");
                }
            } else {
                System.out.println("Opción no válida. Por favor elige 'horas' o 'segundos'.");
            }
        } // fin try
    } // fin main

    public static double convertirSegundosAHoras(double segundos) {
        return segundos / 3600;
    }

    public static double convertirHorasASegundos(double horas) {
        return horas * 3600;
    }
} // fin clase

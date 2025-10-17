
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Qué unidad va a ingresar? (C o F): ");

            String opcion = input.next().trim();

            if (opcion.isEmpty()) {
                System.out.println("No ingresaste ninguna opción.");
                return;
            }

            String op = opcion.toUpperCase();
            if (!op.equals("C") && !op.equals("F")) {
                System.out.println("Opción inválida: por favor ingresa 'C' o 'F'.");
                return;
            }

            System.out.println("Has elegido la opción: " + op);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());
        }

    } // fin main

} // fin clase

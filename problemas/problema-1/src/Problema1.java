import java.util.Scanner;

/**
 * Determina la tasa de impuesto según la condición de estudiante y el catálogo.
 * Entradas: 1 (verdadero) o 0 (falso) para cada condición.
 * Salida: tasa aplicable de 0%, 8% o 16%.
 */
public class Problema1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean estudiante = leerCondicion(scanner, "¿El comprador es estudiante acreditado? (1=Sí, 0=No): ");
        boolean educativo = leerCondicion(scanner, "¿El equipo es de catálogo educativo? (1=Sí, 0=No): ");

        int tasa = calcularTasa(estudiante, educativo);
        System.out.println("Tasa de impuesto aplicable: " + tasa + "%");
    }

    static int calcularTasa(boolean estudiante, boolean educativo) {
        if (estudiante && educativo) {
            return 0;
        }
        if (estudiante || educativo) {
            return 8;
        }
        return 16;
    }

    private static boolean leerCondicion(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if ("1".equals(entrada)) {
                return true;
            }
            if ("0".equals(entrada)) {
                return false;
            }
            System.out.println("Entrada no válida. Escriba 1 o 0.");
        }
    }
}

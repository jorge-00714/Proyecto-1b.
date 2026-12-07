import java.util.Locale;
import java.util.Scanner;

/**
 * Calcula el vector de desplazamiento y la distancia entre dos puntos 2D.
 * Entradas: coordenadas x1, y1, x2 y y2 como números reales finitos.
 * Salidas: incrementos en x e y, y la magnitud del vector.
 */
public class Problema2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double x1 = leerCoordenada(scanner, "Coordenada x1 del punto inicial: ");
        double y1 = leerCoordenada(scanner, "Coordenada y1 del punto inicial: ");
        double x2 = leerCoordenada(scanner, "Coordenada x2 del punto final: ");
        double y2 = leerCoordenada(scanner, "Coordenada y2 del punto final: ");

        double incrementoX = x2 - x1;
        double incrementoY = y2 - y1;
        double distancia = Math.hypot(incrementoX, incrementoY);

        System.out.printf(
                Locale.US,
                "Incremento en x: %.6f%nIncremento en y: %.6f%nDistancia: %.6f%n",
                incrementoX,
                incrementoY,
                distancia);
    }

    private static double leerCoordenada(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                double valor = Double.parseDouble(entrada);
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Entrada no válida. Escriba un número real finito.");
                continue;
            }
            System.out.println("La coordenada debe ser un número real finito.");
        }
    }
}

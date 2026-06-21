import java.util.Scanner;
public class calculadora_trigo_basica {

    // Funciones trigonométricas básicas

    public static double seno(double angulo, boolean enGrados) {
        double rad = enGrados ? utilidades.gradosARadianes(angulo) : angulo;
        return Math.sin(rad);
    }

    public static double coseno(double angulo, boolean enGrados) {
        double rad = enGrados ? utilidades.gradosARadianes(angulo) : angulo;
        return Math.cos(rad);
    }

    public static double tangente(double angulo, boolean enGrados) {
        double rad = enGrados ? utilidades.gradosARadianes(angulo) : angulo;
        return Math.tan(rad);
    }
    // Menú interactivo

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== Calculadora Trigonométrica ===");
            System.out.println("[1] Seno");
            System.out.println("[2] Coseno");
            System.out.println("[3] Tangente");
            System.out.println("[0] Salir");
            System.out.print("Elija una opción: ");

            String opcionTexto = scanner.nextLine();

            // Validar que la opción sea un número
            if (!utilidades.esNumeroValido(opcionTexto)) {
                System.out.println("Eso no es un número válido. Intente de nuevo.");
                continue; // vuelve al inicio del while sin avanzar
            }

            int opcion = (int) Double.parseDouble(opcionTexto);

            if (opcion == 0) {
                continuar = false;
                System.out.println("¡Hasta luego!");
                continue;
            }

            if (opcion < 1 || opcion > 3) {
                System.out.println("Opción fuera de rango. Elija 1, 2, 3 o 0.");
                continue;
            }

            // Pedir el ángulo
            System.out.print("Ingrese el ángulo en grados: ");
            String anguloTexto = scanner.nextLine();

            if (!utilidades.esNumeroValido(anguloTexto)) {
                System.out.println("Eso no es un número válido. Intente de nuevo.");
                continue;
            }

            double angulo = Double.parseDouble(anguloTexto);

            double resultado;
            String nombre;

            switch (opcion) {
                case 1:
                    resultado = seno(angulo, true);
                    nombre = "sin";
                    break;
                case 2:
                    resultado = coseno(angulo, true);
                    nombre = "cos";
                    break;
                case 3:
                    resultado = tangente(angulo, true);
                    nombre = "tan";
                    break;
                default:
                    resultado = 0;
                    nombre = "";
            }

            System.out.println(nombre + "(" + angulo + "°) = " + resultado);
        }

        scanner.close();
    }
}

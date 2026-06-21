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

    // Funciones trigonométricas inversas

    /**
     * Calcula el arcoseno. Dominio: [-1, 1].
     */
    public static double arcoseno(double valor, boolean enGrados) {
        if (!utilidades.enDominio(valor)) {
            throw new IllegalArgumentException(
                "arcsin no está definido para " + valor + ". El dominio es [-1, 1]."
            );
        }
        double resultado = Math.asin(valor);
        return enGrados ? utilidades.radianesAGrados(resultado) : resultado;
    }

    /**
     * Calcula el arcocoseno. Dominio: [-1, 1].
     */
    public static double arcocoseno(double valor, boolean enGrados) {
        if (!utilidades.enDominio(valor)) {
            throw new IllegalArgumentException(
                "arccos no está definido para " + valor + ". El dominio es [-1, 1]."
            );
        }
        double resultado = Math.acos(valor);
        return enGrados ? utilidades.radianesAGrados(resultado) : resultado;
    }

    /**
     * Calcula el arcotangente. Dominio: todos los reales.
     */
    public static double arcotangente(double valor, boolean enGrados) {
        double resultado = Math.atan(valor);
        return enGrados ? utilidades.radianesAGrados(resultado) : resultado;
    }

    // Menú interactivo

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== Calculadora Trigonométrica ===");
            System.out.println("── Básicas ──");
            System.out.println("[1] Seno");
            System.out.println("[2] Coseno");
            System.out.println("[3] Tangente");
            System.out.println("── Inversas ──");
            System.out.println("[4] Arcoseno   (entrada entre -1 y 1)");
            System.out.println("[5] Arcocoseno (entrada entre -1 y 1)");
            System.out.println("[6] Arcotangente");
            System.out.println("[0] Salir");
            System.out.print("Elija una opción: ");

            String opcionTexto = scanner.nextLine();

            if (!utilidades.esNumeroValido(opcionTexto)) {
                System.out.println("Eso no es un número válido. Intente de nuevo.");
                continue;
            }

            int opcion = (int) Double.parseDouble(opcionTexto);

            if (opcion == 0) {
                continuar = false;
                System.out.println("¡Hasta luego!");
                continue;
            }

            if (opcion < 1 || opcion > 6) {
                System.out.println("Opción fuera de rango. Elija un número del 0 al 6.");
                continue;
            }

            // Pedir el valor de entrada
            String mensajeEntrada = (opcion >= 4 && opcion <= 6)
                ? "Ingrese el valor: "
                : "Ingrese el ángulo en grados: ";
            System.out.print(mensajeEntrada);

            String entradaTexto = scanner.nextLine();

            if (!utilidades.esNumeroValido(entradaTexto)) {
                System.out.println("Eso no es un número válido. Intente de nuevo.");
                continue;
            }

            double entrada = Double.parseDouble(entradaTexto);

            // Validar dominio para arcsin y arccos
            if ((opcion == 4 || opcion == 5) && !utilidades.enDominio(entrada)) {
                System.out.println("Ese valor está fuera del dominio [-1, 1]. Intente de nuevo.");
                continue;
            }

            double resultado;
            String nombre;
            String unidad;

            switch (opcion) {
                case 1:
                    resultado = seno(entrada, true);
                    nombre = "sin";
                    unidad = "";
                    break;
                case 2:
                    resultado = coseno(entrada, true);
                    nombre = "cos";
                    unidad = "";
                    break;
                case 3:
                    resultado = tangente(entrada, true);
                    nombre = "tan";
                    unidad = "";
                    break;
                case 4:
                    resultado = arcoseno(entrada, true);
                    nombre = "arcsin";
                    unidad = "°";
                    break;
                case 5:
                    resultado = arcocoseno(entrada, true);
                    nombre = "arccos";
                    unidad = "°";
                    break;
                case 6:
                    resultado = arcotangente(entrada, true);
                    nombre = "arctan";
                    unidad = "°";
                    break;
                default:
                    resultado = 0;
                    nombre = "";
                    unidad = "";
            }

            if (opcion >= 1 && opcion <= 3) {
                System.out.println(nombre + "(" + entrada + "°) = " + resultado);
            } else {
                System.out.println(nombre + "(" + entrada + ") = " + resultado + unidad);
            }
        }

        scanner.close();
    }
}
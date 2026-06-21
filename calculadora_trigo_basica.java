public class calculadora_trigo_basica {

    // ─────────────────────────────────────────────
    // Funciones trigonométricas básicas
    // ─────────────────────────────────────────────

    /**
     * Calcula el seno de un ángulo.
     */
    public static double seno(double angulo, boolean enGrados) {
        double rad = enGrados ? utilidades.gradosARadianes(angulo) : angulo;
        return Math.sin(rad);
    }

    /**
     * Calcula el coseno de un ángulo.
     */
    public static double coseno(double angulo, boolean enGrados) {
        double rad = enGrados ? utilidades.gradosARadianes(angulo) : angulo;
        return Math.cos(rad);
    }

    /**
     * Calcula la tangente de un ángulo.
     */
    public static double tangente(double angulo, boolean enGrados) {
        double rad = enGrados ? utilidades.gradosARadianes(angulo) : angulo;
        return Math.tan(rad);
    }

    public static void main(String[] args) {
        System.out.println("sin(90°) = " + seno(90, true));   // debería dar 1.0
        System.out.println("cos(0°)  = " + coseno(0, true));  // debería dar 1.0
        System.out.println("tan(45°) = " + tangente(45, true)); // debería dar ~1.0
    }
}
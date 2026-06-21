public class utilidades {

    /**
     * Convierte grados a radianes.
    */
    public static double gradosARadianes(double grados) {
        return grados * Math.PI / 180.0;
    }

    /**
     * Convierte radianes a grados.
     */
    public static double radianesAGrados(double radianes) {
        return radianes * 180.0 / Math.PI;
    }

    /**
     * Verifica si una cadena representa un número válido.
     */
    public static boolean esNumeroValido(String texto) {
        try {
            Double.parseDouble(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Verifica si el valor está en el dominio de arcsin y arccos [-1, 1].
     */
    public static boolean enDominio(double valor) {
        return valor >= -1.0 && valor <= 1.0;
    }
}
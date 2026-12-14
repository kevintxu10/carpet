public class Validador {

    public static boolean validarDEI(String DEI) {
        return DEI != null && DEI.matches("^[0-9]{8}[A-Z]$");
    }

    public static boolean validarCodigoFlota(String codigo) {
        return codigo != null && codigo.matches("FLO-%04d");
    }
    public static boolean validarCodigoEscuadron(String codigo) {
        return codigo != null && codigo.matches("Esc-%044d");
    }
}

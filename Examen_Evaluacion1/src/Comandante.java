import java.time.LocalDate;

public class Comandante extends Piloto {

    private static int contador = 0;
    private String codComandante;
    private double Estrategia;
    private double Liderazgo;

    public Comandante(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String nunIdentificacion, TipoNave tipoNave, Rango rango, int idPiloto, String indicativo, LocalDate fechaAlta, int horasVuelo, boolean punteria, boolean maniobra, String codComandante, double estrategia, double liderazgo) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen, nunIdentificacion, tipoNave, rango, idPiloto, indicativo, fechaAlta, horasVuelo, punteria, maniobra);
        this.codComandante = String.format("CMD-%04d", ++contador);
        this.Estrategia = estrategia;
        this.Liderazgo = liderazgo;
    }

    public String getCodComandante() {
        return codComandante;
    }

    public double getEstrategia() {
        return Estrategia;
    }

    public double getLiderazgo() {
        return Liderazgo;
    }

    public void setEstrategia(double estrategia) {
        Estrategia = estrategia;
    }

    public void setLiderazgo(double liderazgo) {
        Liderazgo = liderazgo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("codComandante").append(this.codComandante).append("\n");
        sb.append("Estrategia").append(this.Estrategia).append("\n");
        sb.append("Liderazgo").append(this.Liderazgo).append("\n");
        return sb.toString();
    }
}


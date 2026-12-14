import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Piloto extends Humanoide {

    private static final DateTimeFormatter DTF_FECHA = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    protected TipoNave TipoNave;
    protected Rango rango;
    protected int idPiloto;
    protected String indicativo;
    protected LocalDate FechaAlta;
    protected int HorasVuelo;
    protected boolean punteria;
    protected boolean maniobra;

    public Piloto(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String nunIdentificacion, TipoNave tipoNave, Rango rango, int idPiloto, String indicativo, LocalDate fechaAlta, int horasVuelo, boolean punteria, boolean maniobra) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen, nunIdentificacion);
        this.TipoNave = tipoNave;
        this.rango = rango;
        this.idPiloto = idPiloto;
        this.indicativo = indicativo;
        this.FechaAlta = fechaAlta;
        this.HorasVuelo = horasVuelo;
        this.punteria = punteria;
        this.maniobra = maniobra;
    }

    public TipoNave getTipoNave() {
        return TipoNave;
    }

    public Rango getRango() {
        return rango;
    }

    public String getIndicativo() {
        return indicativo;
    }

    public int getIdPiloto() {
        return idPiloto;
    }

    public LocalDate getFechaAlta() {
        return FechaAlta;
    }

    public int getHorasVuelo() {
        return HorasVuelo;
    }

    public boolean isPunteria() {
        return punteria;
    }

    public boolean isManiobra() {
        return maniobra;
    }

    public void setTipoNave(TipoNave tipoNave) {
        TipoNave = tipoNave;
    }

    public void setPunteria(boolean punteria) {
        this.punteria = punteria;
    }

    public void setManiobra(boolean maniobra) {
        this.maniobra = maniobra;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("TipoNave").append(this.TipoNave).append("\n");
        sb.append("Rango").append(this.rango).append("\n");
        sb.append("idPiloto").append(this.idPiloto).append("\n");
        sb.append("indicativo").append(this.indicativo).append("\n");
        sb.append("FechaAlta").append(this.FechaAlta.format(DTF_FECHA)).append("\n");
        sb.append("HorasVuelo").append(this.HorasVuelo).append("\n");
        sb.append("punteria: ").append(this.punteria ? "SI" : "NO").append("\n");
        sb.append("maniobra: ").append(this.maniobra ? "SI" : "NO").append("\n");
        return sb.toString();
    }

    public String mostrarInformacionPilotos() { return toString(); }
}

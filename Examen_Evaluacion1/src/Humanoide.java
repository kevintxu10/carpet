import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Humanoide {
    private static final DateTimeFormatter DTF_FECHA = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    protected String nombre;
    protected LocalDate FechaNacimiento;
    protected String DEI;
    protected String PlanetaOrigen;
    protected String NunIdentificacion;

    public Humanoide(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String nunIdentificacion) {
        this.nombre = nombre;
        this.FechaNacimiento = fechaNacimiento;
        this.DEI = DEI;
        this.PlanetaOrigen = planetaOrigen;
        this.NunIdentificacion = nunIdentificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNacimiento() {
        return FechaNacimiento;
    }

    public String getDEI() {
        return DEI;
    }

    public String getPlanetaOrigen() {
        return PlanetaOrigen;
    }

    public String getNunIdentificacion() {
        return NunIdentificacion;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("FechaNacimiento").append(this.FechaNacimiento.format(DTF_FECHA)).append("\n");
        sb.append("DEI: ").append(this.DEI).append("\n");
        sb.append("PlanetaOrigen").append(this.DEI).append("\n");
        sb.append("NunIdentificacion").append(this.DEI).append("\n");
        return sb.toString();
    }
}

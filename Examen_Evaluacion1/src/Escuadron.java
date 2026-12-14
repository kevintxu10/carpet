import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;

public class Escuadron {

    private static int contador = 0;
    private String nombre;
    private String codigo;
    private LocalDate FechaCreacion;
    private Comandante comandante;
    private int MaximoPilotos;
    private Piloto[] pilotos;
    private int numEscuadron;
    private int numPilotos;


    public Escuadron(String nombre, String codigo, LocalDate fechaCreacion, Comandante comandante, int maximoPilotos, Piloto[] pilotos) {
        this.nombre = nombre;
        this.codigo = String.format("Esc-%044d", ++contador);
        this.FechaCreacion = fechaCreacion;
        this.comandante = comandante;
        this.MaximoPilotos = maximoPilotos;
        this.pilotos = pilotos;
    }

    public Escuadron(String nombre, String pilotos) {
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaCreacion() {
        return FechaCreacion;
    }

    public Comandante getComandante() {
        return comandante;
    }

    public Piloto[] getPilotos() {
        return pilotos;
    }

    public int getMaximoPilotos() {
        return MaximoPilotos;
    }

    @Override
    public String toString() {
        return "Escuadron{" +
                "nombre='" + nombre + '\'' +
                ", codigo='" + codigo + '\'' +
                ", FechaCreacion=" + FechaCreacion +
                ", comandante=" + comandante +
                ", MaximoPilotos=" + MaximoPilotos +
                ", pilotos=" + Arrays.toString(pilotos) +
                '}';
    }

    public static boolean esMayorDeEdad(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) return false;
        return Period.between(fechaNacimiento, LocalDate.now()).getYears() >= 18;
    }

    public boolean removePiloto(Piloto p) {
        if (p == null) return false;
        for (int i = 0; i < numPilotos; i++) {
            if (pilotos[i] != null && pilotos[i].getNombre().equalsIgnoreCase(p.getNombre())) {
                for (int j = i; j < numPilotos - 1; j++) {
                    pilotos[j] = pilotos[j + 1];
                }
                pilotos[--numPilotos] = null;
                return true;
            }
        }
        return false;
    }

    



}

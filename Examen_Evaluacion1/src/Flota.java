import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
import java.time.LocalDate;
import java.util.Arrays;

public class Flota {
    private static int contador = 0;
    private String nombre;
    private String codigo;
    private LocalDate FechaCreacion;
    private String comandante ;
    private int MaximoEscuadrones ;
    private Escuadron[] escuadrones;
    private Piloto[] reservaPiloto;
    private int numEscuadron;

    public Flota(String nombre, String codigo, LocalDate fechaCreacion, String comandante, int maximoEscuadrones, Escuadron[] escuadron, Piloto[] reservaPiloto) {
        this.nombre = nombre;
        this.codigo = String.format("FLO-%04d", ++contador);
        this.FechaCreacion = fechaCreacion;
        this.comandante = comandante;
        this.MaximoEscuadrones = maximoEscuadrones;
        this.escuadrones = escuadrones;
        this.reservaPiloto = new Piloto[10];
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

    public String getComandante() {
        return comandante;
    }

    public int getMaximoEscuadrones() {
        return MaximoEscuadrones;
    }

    public Escuadron[] getEscuadron() {
        return escuadrones;
    }

    public Piloto[] getReservaPiloto() {
        return reservaPiloto;
    }

    @Override
    public String toString() {
        return "Flota{" +
                "nombre='" + nombre + '\'' +
                ", codigo='" + codigo + '\'' +
                ", FechaCreacion=" + FechaCreacion +
                ", comandante='" + comandante + '\'' +
                ", MaximoEscuadrones=" + MaximoEscuadrones +
                ", escuadron=" + Arrays.toString(escuadrones) +
                ", reservaPiloto=" + Arrays.toString(reservaPiloto) +
                '}';
    }

    public Escuadron buscarEscuadronPorCodigo(String codigo) {
        if (codigo == null) return null;
        for (int i = 0; i < numEscuadron; i++) {
            if (escuadrones[i] != null && escuadrones[i].getCodigo().equalsIgnoreCase(codigo)) {
                return escuadrones[i];
            }
        }
        return null;
    }

    public boolean registrarEscuadron(Escuadron e) {
        if (e == null || buscarEscuadronPorCodigo(e.getCodigo()) != null) return false;
        if (numEscuadron == escuadrones.length) aumentarEscuadrones();
        escuadrones[numEscuadron++] = e;
        return true;
    }

    private void aumentarEscuadrones() {
        Escuadron[] aux = new Escuadron[escuadrones.length * 2];
        for (int i = 0; i < numEscuadron; i++) aux[i] = escuadrones[i];
        escuadrones = aux;
    }
}



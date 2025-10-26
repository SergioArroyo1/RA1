import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimientos implements Serializable {
    private static final long serialVersionUID = 1L;

    private LocalDateTime fecha;
    private double cantidad;
    private String tipo;

    public Movimientos(double cantidad, String tipo) {
        this.fecha = LocalDateTime.now();
        this.cantidad = cantidad;
        this.tipo = tipo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "Movimiento{tipo='" + tipo + "', cantidad=" + cantidad + ", fecha=" + fecha.format(dtf) + "}";
    }
}
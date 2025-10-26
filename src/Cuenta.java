import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Cuenta implements Serializable {
    private static final long serialVersionUID = 1L;

    private double saldo;
    private Cliente cliente;
    private List<Movimientos> movimientos;

    public Cuenta(Cliente cliente) {
        this.saldo = 0.0;
        this.cliente = cliente;
        this.movimientos = new ArrayList<>();
    }

    public synchronized double getSaldo() {
        return saldo;
    }

    public synchronized void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public synchronized List<Movimientos> getMovimientos() {
        return movimientos;
    }

    public synchronized void setMovimientos(List<Movimientos> movimientos) {
        this.movimientos = movimientos;
    }

    @Override
    public String toString() {
        return "Cuenta{cliente=" + cliente + ", saldo=" + saldo + ", movimientos=" + movimientos + "}";
    }

    public synchronized void ingresarDinero(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que 0.");
            return;
        }
        saldo += cantidad;
        movimientos.add(new Movimientos(cantidad, "Ingreso"));
    }

    public synchronized void retirarDinero(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que 0.");
            return;
        }
        if (cantidad > saldo) {
            System.out.println("Saldo insuficiente para retirar " + cantidad + "€.");
            return;
        }
        saldo -= cantidad;
        movimientos.add(new Movimientos(cantidad, "Retirada"));
    }

    // Exporta los movimientos a CSV dentro de la carpeta "datos".
    public void exportarCSV(String nombreFichero) throws IOException {
        File carpeta = new File("datos");
        if (!carpeta.exists()) carpeta.mkdirs();
        File fichero = new File(carpeta, nombreFichero);

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(fichero)))) {
            pw.println("fecha,tipo,cantidad");
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            for (Movimientos m : movimientos) {
                pw.printf("%s,%s,%.2f%n", m.getFecha().format(dtf), m.getTipo(), m.getCantidad());
            }
        }
    }

    // Exporta los movimientos a un XML muy simple.
    public void exportarXML(String nombreFichero) throws IOException {
        File carpeta = new File("datos");
        if (!carpeta.exists()) carpeta.mkdirs();
        File fichero = new File(carpeta, nombreFichero);

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(fichero)))) {
            pw.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            pw.println("<movimientos>");
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            for (Movimientos m : movimientos) {
                pw.println("  <movimiento>");
                pw.println("    <fecha>" + m.getFecha().format(dtf) + "</fecha>");
                pw.println("    <tipo>" + m.getTipo() + "</tipo>");
                pw.println("    <cantidad>" + m.getCantidad() + "</cantidad>");
                pw.println("  </movimiento>");
            }
            pw.println("</movimientos>");
        }
    }

    // Exporta a JSON simple sin librerías externas.
    public void exportarJSON(String nombreFichero) throws IOException {
        File carpeta = new File("datos");
        if (!carpeta.exists()) carpeta.mkdirs();
        File fichero = new File(carpeta, nombreFichero);

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(fichero)))) {
            pw.println("{");
            pw.println("  \"cliente\": {");
            pw.println("    \"dni\": \"" + cliente.getDni() + "\",");
            pw.println("    \"nombre\": \"" + cliente.getNombre() + "\"");
            pw.println("  },");
            pw.println("  \"saldo\": " + String.format("%.2f", saldo) + ",");
            pw.println("  \"movimientos\": [");
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            for (int i = 0; i < movimientos.size(); i++) {
                Movimientos m = movimientos.get(i);
                pw.println("    {");
                pw.println("      \"fecha\": \"" + m.getFecha().format(dtf) + "\",");
                pw.println("      \"tipo\": \"" + m.getTipo() + "\",");
                pw.println("      \"cantidad\": " + m.getCantidad());
                pw.print("    }");
                if (i < movimientos.size() - 1) pw.println(",");
                else pw.println();
            }
            pw.println("  ]");
            pw.println("}");
        }
    }
}

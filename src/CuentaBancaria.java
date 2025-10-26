import java.io.*;
import java.util.Scanner;

public class CuentaBancaria implements Serializable {
    private static final long serialVersionUID = 1L;
    static final String RUTA_DATOS = "datos/cuenta.dat";

    private Cuenta cuenta;

    public CuentaBancaria() {
        Scanner sc = new Scanner(System.in);

        Cuenta cargada = cargarCuenta();
        if (cargada != null) {
            this.cuenta = cargada;
            System.out.println("Cuenta cargada correctamente.");
        } else {
            System.out.println("No se encontró una cuenta guardada. Se creará una nueva cuenta.");
            System.out.print("Ingrese el DNI del cliente: ");
            String dni = sc.nextLine().trim();
            System.out.print("Ingrese el nombre del cliente: ");
            String nombre = sc.nextLine().trim();
            this.cuenta = new Cuenta(new Cliente(dni, nombre));
            System.out.println("Cuenta creada para " + nombre + " (" + dni + ").");
        }
    }

    public void ejecutar() {
        int opcion = 0;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n--- Menú de la Cuenta Bancaria ---");
            System.out.println("1. Ingresar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Ver saldo");
            System.out.println("4. Ver movimientos");
            System.out.println("5. Exportar a CSV");
            System.out.println("6. Exportar a XML");
            System.out.println("7. Exportar a JSON");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            String linea = sc.nextLine();
            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Opción no válida. Intente de nuevo.");
                continue;
            }

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese la cantidad a ingresar: ");
                        String ing = sc.nextLine();
                        try {
                            double ingreso = Double.parseDouble(ing);
                            cuenta.ingresarDinero(ingreso);
                            System.out.println("Ingreso realizado. Saldo actual: " + cuenta.getSaldo() + "€");
                        } catch (NumberFormatException ex) {
                            System.out.println("Cantidad no válida.");
                        }
                        break;
                    case 2:
                        System.out.print("Ingrese la cantidad a retirar: ");
                        String ret = sc.nextLine();
                        try {
                            double retiro = Double.parseDouble(ret);
                            cuenta.retirarDinero(retiro);
                            System.out.println("Operación realizada. Saldo actual: " + cuenta.getSaldo() + "€");
                        } catch (NumberFormatException ex) {
                            System.out.println("Cantidad no válida.");
                        }
                        break;
                    case 3:
                        System.out.println("Saldo actual: " + cuenta.getSaldo() + "€");
                        break;
                    case 4:
                        System.out.println("Movimientos:");
                        cuenta.getMovimientos().forEach(System.out::println);
                        break;
                    case 5:
                        cuenta.exportarCSV("movimientos.csv");
                        System.out.println("Movimientos exportados a datos/movimientos.csv");
                        break;
                    case 6:
                        cuenta.exportarXML("movimientos.xml");
                        System.out.println("Movimientos exportados a datos/movimientos.xml");
                        break;
                    case 7:
                        cuenta.exportarJSON("movimientos.json");
                        System.out.println("Movimientos exportados a datos/movimientos.json");
                        break;
                    case 8:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 8);

        try {
            guardarCuenta(cuenta);
            System.out.println("Cuenta guardada correctamente en " + RUTA_DATOS);
        } catch (Exception e) {
            System.out.println("Error al guardar la cuenta: " + e.getMessage());
        }
    }

    private Cuenta cargarCuenta() {
        File archivo = new File(RUTA_DATOS);
        if (!archivo.exists()) {
            return null;
        }
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(archivo))) {
            Object obj = input.readObject();
            if (obj instanceof Cuenta) {
                return (Cuenta) obj;
            } else {
                System.out.println("El archivo no contiene una Cuenta válida.");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error al cargar la cuenta: " + e.getMessage());
            return null;
        }
    }

    private void guardarCuenta(Cuenta cuenta) throws IOException {
        File carpeta = new File("datos");
        if (!carpeta.exists()) carpeta.mkdirs();
        File archivo = new File(carpeta, "cuenta.dat");

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(archivo))) {
            output.writeObject(cuenta);
        }
    }

    // Método para permitir invocarlo desde Main de forma sencilla
    public static void ejecutarApp() {
        CuentaBancaria app = new CuentaBancaria();
        app.ejecutar();
    }
}


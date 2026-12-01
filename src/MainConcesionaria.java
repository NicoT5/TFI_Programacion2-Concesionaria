import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class MainConcesionaria {

    private static final String ARCHIVO_STOCK = "stock.txt";
    private static Scanner scanner = new Scanner(System.in);
    private static Repositorio<Vehiculo> stock = new Repositorio<>();

    public static void main(String[] args) {
        // Al iniciar, cargamos los vehículos guardados previamente en el archivo
        cargarStockDesdeArchivo();

        int opcion = 0;
        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN - CONCESIONARIA ===");
            System.out.println("1. Agregar vehículo");
            System.out.println("2. Listar vehículos en stock");
            System.out.println("3. Buscar vehículo por Número de Chasis");
            System.out.println("4. Eliminar vehículo por Número de Chasis");
            System.out.println("5. Filtrar vehículos por Estado (NUEVO / USADO)");
            System.out.println("6. Guardar y Salir");

            opcion = pedirEntero("Elija una opción: ");

            switch (opcion) {
                case 1:
                    agregarVehiculo();
                    break;
                case 2:
                    listarVehiculos();
                    break;
                case 3:
                    buscarVehiculo();
                    break;
                case 4:
                    eliminarVehiculo();
                    break;
                case 5:
                    filtrarPorEstado();
                    break;
                case 6:
                    guardarStockEnArchivo();
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción incorrecta. Intente de nuevo.");
            }
        } while (opcion != 6);

        scanner.close();
    }

    // --- MÉTODOS DEL MENÚ ---

    private static void agregarVehiculo() {
        System.out.println("\n--- NUEVO VEHÍCULO ---");
        System.out.println("Seleccione tipo: 1. Auto | 2. Camioneta | 3. Moto");
        int tipo = pedirEntero("Tipo: ");

        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo de vehículo inválido.");
            return;
        }

        try {
            String chasis = pedirTexto("Número de Chasis: ");
            String marca = pedirTexto("Marca: ");
            String modelo = pedirTexto("Modelo: ");
            int anio = pedirEntero("Año: ");
            String color = pedirTexto("Color: ");
            double precio = pedirDouble("Precio base ($): ");
            int km = pedirEntero("Kilometraje (0 si es 0 Km): ");

            // Validación de reglas de negocio usando nuestra Excepción Propia
            if (precio <= 0 || km < 0) {
                throw new VehiculoException("El precio debe ser mayor a 0 y el kilometraje no puede ser negativo.");
            }

            Vehiculo nuevo = null;

            if (tipo == 1) {
                System.out.println("Carrocería: 1. SEDAN | 2. HATCHBACK | 3. COUPE");
                int opCarr = pedirEntero("Elija carrocería: ");
                TipoCarroceria carroceria = TipoCarroceria.SEDAN;
                if (opCarr == 2) {
                    carroceria = TipoCarroceria.HATCHBACK;
                } else if (opCarr == 3) {
                    carroceria = TipoCarroceria.COUPE;
                }
                nuevo = new Auto(chasis, marca, modelo, anio, color, precio, km, carroceria);

            } else if (tipo == 2) {
                System.out.println("Carrocería: 1. PICKUP | 2. SUV");
                int opCarr = pedirEntero("Elija carrocería: ");
                TipoCarroceria carroceria = (opCarr == 2) ? TipoCarroceria.SUV : TipoCarroceria.PICKUP;

                System.out.println("¿Es 4x4? 1. Sí | 2. No");
                int opTraccion = pedirEntero("Opción: ");
                boolean es4x4 = (opTraccion == 1);

                nuevo = new Camioneta(chasis, marca, modelo, anio, color, precio, km, carroceria, es4x4);

            } else if (tipo == 3) {
                String estilo = pedirTexto("Estilo de moto (Urbana, Enduro, Scooter, Pista): ");
                int cilindrada = pedirEntero("Cilindrada (cc): ");
                if (cilindrada <= 0) {
                    throw new VehiculoException("La cilindrada debe ser mayor a 0.");
                }
                nuevo = new Moto(chasis, marca, modelo, anio, color, precio, km, estilo, cilindrada);
            }

            stock.agregar(nuevo);
            guardarStockEnArchivo();
            System.out.println("Vehículo registrado con éxito. Estado asignado: " + nuevo.getEstado());

        } catch (VehiculoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listarVehiculos() {
        System.out.println("\n--- LISTADO DE STOCK ---");
        if (stock.cantidad() == 0) {
            System.out.println("No hay vehículos cargados.");
            return;
        }

        for (Vehiculo v : stock.listar()) {
            // Polimorfismo: v.toString() y v.calcularPrecioFinal() se resuelven según cada subclase
            System.out.println(v.toString() + " | Precio Final: $" + v.calcularPrecioFinal());
        }
    }

    private static void buscarVehiculo() {
        System.out.println("\n--- BUSCAR VEHÍCULO ---");
        String chasis = pedirTexto("Ingrese el Número de Chasis: ");

        try {
            Vehiculo v = buscarPorChasis(chasis);
            System.out.println("Encontrado: " + v.toString() + " | Precio Final: $" + v.calcularPrecioFinal());
        } catch (VehiculoException e) {
            System.out.println("Aviso: " + e.getMessage());
        }
    }

    private static void eliminarVehiculo() {
        System.out.println("\n--- ELIMINAR VEHÍCULO ---");
        String chasis = pedirTexto("Ingrese el Número de Chasis a eliminar: ");

        try {
            Vehiculo v = buscarPorChasis(chasis);
            stock.eliminar(v);
            guardarStockEnArchivo();
            System.out.println("Vehículo eliminado correctamente.");
        } catch (VehiculoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void filtrarPorEstado() {
        System.out.println("\n--- FILTRAR POR ESTADO ---");
        System.out.println("1. NUEVO (0 Km) | 2. USADO");
        int op = pedirEntero("Elija estado: ");
        EstadoVehiculo buscado = (op == 2) ? EstadoVehiculo.USADO : EstadoVehiculo.NUEVO;

        boolean encontro = false;
        for (Vehiculo v : stock.listar()) {
            if (v.getEstado() == buscado) {
                System.out.println(v.toString() + " | Precio Final: $" + v.calcularPrecioFinal());
                encontro = true;
            }
        }

        if (!encontro) {
            System.out.println("No hay vehículos en estado " + buscado + ".");
        }
    }

    // --- MÉTODOS AUXILIARES ---

    private static Vehiculo buscarPorChasis(String chasis) throws VehiculoException {
        for (Vehiculo v : stock.listar()) {
            if (v.getNumeroChasis().equalsIgnoreCase(chasis)) {
                return v;
            }
        }
        throw new VehiculoException("No existe un vehículo con el chasis: " + chasis);
    }

    private static void cargarStockDesdeArchivo() {
        try {
            List<Vehiculo> cargados = GestorArchivo.leer(ARCHIVO_STOCK);
            for (Vehiculo v : cargados) {
                stock.agregar(v);
            }
            System.out.println("Datos cargados desde archivo (" + stock.cantidad() + " vehículos).");
        } catch (IOException | VehiculoException e) {
            System.out.println("No se pudo cargar el archivo inicial: " + e.getMessage());
        }
    }

    private static void guardarStockEnArchivo() {
        try {
            GestorArchivo.guardar(stock.listar(), ARCHIVO_STOCK);
        } catch (IOException e) {
            System.out.println("Error al guardar en archivo: " + e.getMessage());
        }
    }

    // Controles de Data-Entry usando Wrappers para evitar que el programa falle si ingresan letras
    private static String pedirTexto(String mensaje) {
        String texto = "";
        while (texto.isEmpty()) {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El dato no puede estar vacío.");
            }
        }
        return texto;
    }

    private static int pedirEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada); // Wrapper Integer para parseo seguro
            } catch (NumberFormatException e) {
                System.out.println("Dato inválido. Ingrese un número entero.");
            }
        }
    }

    private static double pedirDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Double.parseDouble(entrada); // Wrapper Double para parseo seguro
            } catch (NumberFormatException e) {
                System.out.println("Dato inválido. Ingrese un número decimal válido.");
            }
        }
    }
}

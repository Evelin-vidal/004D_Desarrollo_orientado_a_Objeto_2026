import java.util.ArrayList;
import java.util.Scanner;

public class Tienda {
    static ArrayList<Producto> inventario = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarMenu();

    }

    public static void mostrarMenu() {
        boolean mostrar_menu = true;

        while (mostrar_menu) {
            System.out.println("1. Registrar producto");
            System.out.println("2. Listar inventario");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Vender producto");
            System.out.println("5. Resumen del inventario");
            System.out.println("6. Salir");
            System.out.println("7. Insertar datos de prueba");
            System.out.println("Ingrese su opcion: ");

            String opcion_menu = sc.nextLine();

            switch (opcion_menu) {
                case "1":
                    registrarProducto();
                    break;
                case "2":
                    listarInventario();
                    break;
                case "3":
                    BuscarProductoPorNombre();
                    break;
                case "4":
                    venderProducto();
                    break;
                case "5":
                    resumenInventario();

                    break;
                case "6":

                    break;
                case "7":
                    insertarDatosdePrueba();
                    break;
                default:
                    mostrarMensaje("Opción ingresada no es válida.", "ERROR");
                    break;
            }
        }
    }

    static public void registrarProducto() {
        Boolean mostrar_menu = true;
        while (mostrar_menu) {
            System.out.println("1. Registrar producto fisico");
            System.out.println("2. Registrar producto digital");
            System.out.println("3. Volver al menu");

            System.out.println("Elija su opcion: ");

            String opcion_registro_juego = sc.nextLine();

            switch (opcion_registro_juego) {
                case "1":
                    registrarProductoFisico();
                    break;
                case "2":
                    registrarProductoDigital();
                    break;
                case "3":
                    mostrar_menu = false;
                    break;
                default:
                    break;
            }

        }
    }

    static public void registrarProductoFisico() {
        try {
            System.out.println("Ingrese nombre juego: ");
            String nombre = sc.nextLine();

            System.out.println("Ingrese precio base del juego: ");
            int precioBases = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese stock juego: ");
            int stock = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese costo envio: ");
            int costoEnvio = Integer.parseInt(sc.nextLine());

            ProductoFisico juego = new ProductoFisico(nombre, precioBases, stock, costoEnvio);

            // Se añade a la lista unificada
            inventario.add(juego);
            mostrarMensaje("Producto físico registrado con éxito.", "OK");

        } catch (NumberFormatException e) {
            // Atrapa el error si el usuario tipea letras en vez de números
            mostrarMensaje("Ingresaste texto donde se esperaba un número. Registro cancelado.", "ERROR");
        }
    }

    static public void registrarProductoDigital() {
        try {
            System.out.println("Ingrese nombre juego: ");
            String nombre = sc.nextLine();

            System.out.println("Ingrese precio juego: ");
            int precioBases = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese stock juego: ");
            int stock = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese descuento: ");
            int descuento = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese la plataforma del juego: ");
            String plataforma = sc.nextLine();

            ProductoDigital juego = new ProductoDigital(nombre, precioBases, stock, descuento, plataforma);

            // Se añade a la lista unificada
            inventario.add(juego);
            mostrarMensaje("Producto digital registrado con éxito.", "OK");

        } catch (NumberFormatException e) {
            // Atrapa el error si el usuario tipea letras en vez de números
            mostrarMensaje("Ingresaste texto donde se esperaba un número. Registro cancelado.", "ERROR");
        }
    }

    static public void listarInventario() {
        System.out.println("---- INVENTARIO GENERAL ----");
        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (Producto p : inventario) {
            // Llama automáticamente a la versión correspondiente de mostrarInfo() (Físico o
            // Digital)
            System.out.println(p.mostrarInfo());
        }
    }

    static void BuscarProductoPorNombre() {
        System.out.println("Ingrese nombre de juego a buscar: ");
        String nombre_a_buscar = sc.nextLine().toLowerCase();
        boolean encontrado = false;

        for (Producto p : inventario) {
            if (p.getNombre().toLowerCase().contains(nombre_a_buscar)) {
                System.out.println(p.mostrarInfo());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron coincidencias.");
        }
    }

    static void insertarDatosdePrueba() {
        System.out.println("Insertar datos prueba");
        inventario.add(new ProductoFisico("Pokemon", 45000, 10, 2500));
        inventario.add(new ProductoFisico("Factorio", 18000, 60, 2500));
        inventario.add(new ProductoFisico("Pes", 32000, 100, 3000));

        inventario.add(new ProductoDigital("Sonic", 17000, 10, 10, "pc"));
        inventario.add(new ProductoDigital("undertale", 15000, 10, 10, "switch"));
    }

    public static void venderProducto() {
        System.out.println("--- VENDER PRODUCTO ---");

        // Si no hay productos, salimos del método
        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
            return;
        }

        // 1. Mostrar productos con su índice
        for (int i = 0; i < inventario.size(); i++) {
            // Aprovechamos el polimorfismo para obtener el nombre y stock sin importar si
            // es físico o digital
            Producto p = inventario.get(i);
            System.out.println("Índice [" + i + "] - " + p.getNombre() + " (Stock: " + p.getStock() + ")");
        }

        try {
            // 2. Pedir y validar el índice
            System.out.println("Ingrese el índice del producto a vender: ");
            int indice = Integer.parseInt(sc.nextLine());

            if (indice < 0 || indice >= inventario.size()) {
                mostrarMensaje("El índice ingresado no existe.", "ERROR");
                return; // Corta la ejecución y vuelve al menú
            }

            // 3. Pedir y validar la cantidad
            System.out.println("Ingrese la cantidad a vender: ");
            int cantidad = Integer.parseInt(sc.nextLine());

            Producto productoSeleccionado = inventario.get(indice);

            if (cantidad <= 0) {
                mostrarMensaje("La cantidad debe ser un número positivo mayor a 0.", "ERROR");
            } else if (cantidad > productoSeleccionado.getStock()) {
                mostrarMensaje("Stock insuficiente. Solo quedan " + productoSeleccionado.getStock() + " unidades.", "ERROR");
            } else {
                // 4. Procesar la venta si todo es válido
                int nuevoStock = productoSeleccionado.getStock() - cantidad;
                productoSeleccionado.setStock(nuevoStock);

                int totalVenta = cantidad * productoSeleccionado.calcularPrecioFinal();
                mostrarMensaje("Venta realizada con éxito.", "OK");
                System.out.println("Total a pagar: $" + totalVenta);
            }

        } catch (NumberFormatException e) {
            // Atrapa el error si el usuario escribe texto en lugar de un número
            mostrarMensaje("Debe ingresar valores numéricos.", "ERROR");
        }
    }

    static public void resumenInventario() {
        System.out.println("--- RESUMEN DEL INVENTARIO ---");
        int cantidadFisicos = 0;
        int cantidadDigitales = 0;
        long valorTotalInventario = 0; // Usamos long por si el monto es muy grande

        for (Producto p : inventario) {
            // R10 exige usar instanceof aquí
            if (p instanceof ProductoFisico) {
                cantidadFisicos++;
            } else if (p instanceof ProductoDigital) {
                cantidadDigitales++;
            }

            // Sumamos (precio final * stock) de cada producto
            valorTotalInventario += (p.calcularPrecioFinal() * p.getStock());
        }

        System.out.println("Total de productos registrados: " + inventario.size());
        System.out.println("Cantidad de físicos: " + cantidadFisicos);
        System.out.println("Cantidad de digitales: " + cantidadDigitales);
        System.out.println("Valor total del inventario: $" + valorTotalInventario);
    }

    // Método 1: Imprime un mensaje simple
    static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    // Método 2 (Sobrecargado): Imprime un mensaje con un tipo (Ej: [ERROR], [OK])
    static void mostrarMensaje(String mensaje, String tipo) {
        System.out.println("[" + tipo.toUpperCase() + "] " + mensaje);
    }
}
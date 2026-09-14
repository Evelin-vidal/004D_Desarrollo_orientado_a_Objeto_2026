import java.util.ArrayList;
import java.util.Scanner;

public class Tienda {
    static ArrayList<ProductoFisico> coleccion_juegos_fisicos = new ArrayList<>();

    static ArrayList<ProductoDigital> coleccion_juegos_digitales = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarMenu();
        
    }
    
    public static void mostrarMenu(){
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
                    
                    break;
                case "6":
                    
                    break;
                case "7":
                    insertarDatosdePrueba();
                    break;
                default:
                    break;
            }
        }
    }

    static public void registrarProducto(){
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

    static public void registrarProductoFisico(){
        System.out.println("Ingrese nombre juego: ");
        String nombre = sc.nextLine();

        System.out.println("Ingrese precio base del juego: ");
        int precioBases = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese stock juego: ");
        int stock = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese costo envio: ");
        int CostoEnvio = Integer.parseInt(sc.nextLine());
        ProductoFisico juego = new ProductoFisico(nombre, precioBases, stock, CostoEnvio);

        //importante estudiar lo de arraylist y .add
        coleccion_juegos_fisicos.add(juego);

    }

        static public void registrarProductoDigital(){
        System.out.println("Ingrese nombre juego: ");
        String nombre = sc.nextLine();

        System.out.println("Ingrese precio juego: ");
        int precioBases = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese stock juego: ");
        int stock = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese descuento: ");
        int descuento = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese la plataforma del juego");
        String plataforma = sc.nextLine();
        ProductoDigital juego = new ProductoDigital(nombre, precioBases, stock, descuento, plataforma);
//ARREGLAR ESTA PARTE CON EL AVA
        //importante estudiar lo de arraylist y .add
        coleccion_juegos_digitales.add(juego);
    }

    static public void listarInventario(){
        System.out.println("----INVENTARIO DE JUEGOS FISICOS----");
        for (ProductoFisico productoFisico : coleccion_juegos_fisicos){
            System.out.println(productoFisico.mostrarInfo());
        }

        System.out.println("----INVENTARIO DE JUEGOS DIGITALES----");
        for (ProductoDigital productoDigital : coleccion_juegos_digitales){
            System.out.println(productoDigital.mostrarInfo());
        }
    }

    static void BuscarProductoPorNombre() {
        System.out.println("Ingrese nombre de juego a buscar: ");
        String nombre_a_buscar = sc.nextLine();
        for (ProductoFisico juego : coleccion_juegos_fisicos){
            if (juego.getNombre().contains(nombre_a_buscar)){
                System.out.println(juego.mostrarInfo());
            }
        }
        for (ProductoDigital juego : coleccion_juegos_digitales){
            if (juego.getNombre().contains(nombre_a_buscar)){
                System.out.println(juego.mostrarInfo());
            }
        }
    }

    static void insertarDatosdePrueba() {
        System.out.println("Insertar datos prueba");
        coleccion_juegos_fisicos.add (new ProductoFisico("Pokemon", 45000, 10, 2500));
        coleccion_juegos_fisicos.add (new ProductoFisico("Factorio", 18000, 60, 2500));
        coleccion_juegos_fisicos.add (new ProductoFisico("Pes", 32000, 100, 3000));

        coleccion_juegos_digitales.add (new ProductoDigital("Sonic", 17000, 10, 10, "pc"));
        coleccion_juegos_digitales.add (new ProductoDigital("undertale", 15000, 10, 10, "switch"));
    }

    //Terminar lo de vender producto¡?¡?¡?¡?¡
    public static void venderProducto(){
        System.out.println("---VENTA PRODUCTO FISICOS---");
        for (int i = 0; i < coleccion_juegos_fisicos.size(); i++) {
            System.out.println("Índice " + i + ": " + coleccion_juegos_fisicos.get(i).getNombre());
        }
    }





}
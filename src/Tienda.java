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
                    
                    break;
                case "4":
                    
                    break;
                case "5":
                    
                    break;
                case "6":
                    
                    break;
                default:
                    break;
            }
        }
    }

    static public void listarInventario(){
        System.out.println("****Listado de juegos fisicos****");
        for (ProductoFisico productoFisico : coleccion_juegos_fisicos){
            System.out.println(productoFisico.mostrarInfo());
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

        System.out.println("Ingrese precio juego: ");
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
}

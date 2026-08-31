import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        mostrarMenu();

    }

    static void mostrarMenu() {
        String opcion_menu;
        boolean mantener_menu = true;
        Personaje personaje_jugador = new Personaje();
        Scanner scanner = new Scanner(System.in);

        while (mantener_menu) {
            System.out.println("Elija su opción");
            System.out.println("1.- Crear personaje");
            System.out.println("2.- Ver personaje");
            System.out.println("3.- Cerrar");
            System.out.println("4.- testeando cosas");

            opcion_menu = scanner.nextLine();

            switch (opcion_menu) {
                case "1":
                    crearPersonaje(scanner, personaje_jugador);
                    break;
                case "2":
                    verDatosDelPersonaje(scanner, personaje_jugador);
                    break;
                case "3":
                    System.out.println("Cosas de opcion 3");
                    mantener_menu = false;
                    break;
                case "4":
                    testeandoCositas();
                    break;
                default:
                    System.out.println("Por favor ingrese una opción valida");
                    break;
            }
        }
    }

    static void testeandoCositas(){
        System.out.println("este es el hacker");
        Personaje hacker = new Hacker();
        hacker.trabajar();

        System.out.println("este es el gamedev                                                                     ");

        Personaje gamedev = new GameDev();
        gamedev.trabajar();

        System.out.println("Este es el programador");
        Personaje programador = new Programador();
        programador.trabajar();

    }

    static void crearPersonaje(Scanner scanner, Personaje personaje_jugador) {
        String opcion_personaje;
        boolean seleccion_personaje = true;
        Hacker amaro = new Hacker();
        Programador alex = new Programador();
        GameDev mati = new GameDev();
        //hacer q el metodo crear personaje m permita seleccionar el tipo de personaje
        //q deseo crear y ademas usted invente un propio tipo de personaje, 
        //finalente no se olvide de agregar los atributos y cmportamiento propios de cada clase.


        System.out.println("Creación del Personaje, seleccione un personaje");
        while (seleccion_personaje) {
            System.out.println("1. Hacker");
            System.out.println("2. Programador");
            System.out.println("3. GameDev");

            opcion_personaje = scanner.nextLine();

            switch (opcion_personaje) {
                case "1":
                    System.out.println("Escogiste al Hacker");
                    PersonajeHacker(scanner, amaro);
                    break;
                case "2":
                    System.out.println("Escogiste al Programador");
                    break;
                case "3":
                    System.out.println("Escogiste al GameDev");
                    break;
                default:
                    System.out.println("Por favor ingrese una opción valida");
                    break;
            }
        }
        System.out.println("¿Cómo llamaras al personaje?");
        String nombre_sin_validar = scanner.nextLine();
        boolean bandera_ciclo_validar_nombre = true;

        while (bandera_ciclo_validar_nombre) {

            if (nombre_sin_validar.length() < 1) {
                System.out.println("Ingrese un nombre valido");
                nombre_sin_validar = scanner.nextLine();
            } else {
                bandera_ciclo_validar_nombre = false;
            }

        }

        personaje_jugador.validarNombre(nombre_sin_validar);
        System.out.println("¿Cómo llamaras al apellido del personaje?");
        personaje_jugador.apellido = scanner.nextLine();
        System.out.println("Asigna la vida del personaje");
        // personaje_jugador.vida = Integer.parseInt(scanner.nextLine());
        personaje_jugador.setVida(Integer.parseInt(scanner.nextLine()));

    }
    static void PersonajeHacker(Scanner scanner, Hacker amaro){
        System.out.println("Asigna la vida del personaje");
        // personaje_jugador.vida = Integer.parseInt(scanner.nextLine());
        amaro.setVida(Integer.parseInt(scanner.nextLine()));
    }

    static void verDatosDelPersonaje(Scanner scanner, Personaje personaje_jugador) {
        System.out.println("Datos del personaje creado");
        System.out.println("Nombre personaje: " + personaje_jugador.mostrarNombre());
        System.out.println("Apellido personaje: " + personaje_jugador.apellido);
        System.out.println("Vida personaje: " + personaje_jugador.getVida());
        System.out.println("¿Se encuentra vivo?: " + personaje_jugador.esta_vivo);

    }

}

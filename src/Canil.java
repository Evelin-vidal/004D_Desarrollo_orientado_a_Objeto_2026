public class Canil {
    public static void main(String[] args) {
        System.out.println("******Bienvenido al Canil******");

        Perro perro_del_profe = new Perro();

        perro_del_profe.nombre = "Gimli";
        perro_del_profe.edad = 6;
        perro_del_profe.peso = 40;
        perro_del_profe.tiene_vacuna = false;

        Perro perro_de_evelin = new Perro();
        perro_de_evelin.nombre = "Canela";
        perro_de_evelin.edad = 5;
        perro_de_evelin.peso = 25;
        perro_de_evelin.tiene_vacuna = true;

        if (perro_de_evelin.edad > 2) {
            System.out.println("La edad de canela es mayor a 2 años");
        } else {
            System.out.println("La edad de canela no es mayor a 2 años");
        }

        if (perro_de_evelin.peso > 20) {
            System.out.println("La canela se considera: Perro pesado");
        } else {
            System.out.println("La canela se considera: Perro liviano");
        }


        System.out.println("Gracias por su visita");
    }

}
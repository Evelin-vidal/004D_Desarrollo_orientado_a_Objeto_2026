public class instagram {
    public static void main(String[] args) {

        crearPublicacion();
    }

    static void crearPublicacion(){
        Publicacion publicacion_amaro = new Publicacion("1", "amaro");
        Publicacion publicacion_evelin = new Publicacion("2", "evelin");
        Publicacion publicacion_pepito = new Publicacion("3", "pepito");

        publicacion_amaro.darLike();
        publicacion_amaro.darLike();
        publicacion_amaro.darLike();
        publicacion_amaro.darLike();
        publicacion_evelin.darLike();
        publicacion_evelin.darLike();
        publicacion_evelin.darLike();
        System.out.println("Los actores son: ");
        System.out.println(publicacion_amaro.getAutor());
        System.out.println(publicacion_evelin.getAutor());
        System.out.println(publicacion_pepito.getAutor());

        System.out.println("Los likes son: ");
        System.out.println(publicacion_pepito.getAutor() + publicacion_pepito.getLikes());
        System.out.println(publicacion_amaro.getAutor() + publicacion_amaro.getLikes());
        System.out.println(publicacion_evelin.getAutor() + publicacion_evelin.getLikes());

    }
}
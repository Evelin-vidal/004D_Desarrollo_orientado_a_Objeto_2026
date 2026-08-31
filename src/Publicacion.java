public class Publicacion {
    private String id;
    private String autor;
    private String fechaCreacion;
    private int likes;
    private boolean estaActiva;

    public Publicacion (String id, String autor){
        this.id = id;
        this.autor = autor;
        this.fechaCreacion = "31/08/2026";
        this.likes = 0;
        this.estaActiva = true;
    }
}
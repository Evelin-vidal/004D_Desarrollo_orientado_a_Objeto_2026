

public abstract class Producto {
    private String nombre;
    private int precioBases;
    private int stock;

    Producto(String nombre, int precioBases, int stock) {
        this.nombre = nombre;
        this.precioBases = precioBases;
        this.stock = stock;
    }

    public String getNombre(){
        return this.nombre;
    }

    public int getPrecioBase(){
        return  this.precioBases;
    }

    public int getStock(){
        return this.stock;
    }
    public void setStock(int stock){
        this.stock = stock;
    }

    public abstract int calcularPrecioFinal();

    public String mostrarInfo(){
        return "Juego: " + this.nombre + " tiene un precio base de " + this.precioBases + " . Stock: " + this.stock + " Precio final: " + this.calcularPrecioFinal();
    }


    
}

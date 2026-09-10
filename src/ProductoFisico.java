public class ProductoFisico extends Producto{
    private int CostoEnvio;

    ProductoFisico(String nombre, int precioBases, int stock, int CostoEnvio){
        super(nombre, precioBases, stock);
        this.CostoEnvio = CostoEnvio;
    }

    @Override
    public int calcularPrecioFinal(){
        return this.getPrecioBase() + this.CostoEnvio;
    }

    public int getCostoEnvio(){
        return this.CostoEnvio;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "y el costo de envio es: " + this.CostoEnvio;
    }
    
}

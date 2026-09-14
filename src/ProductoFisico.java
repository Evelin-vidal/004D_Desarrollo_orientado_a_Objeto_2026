public class ProductoFisico extends Producto{
    private int CostoEnvio;

    //metodo constructor, cn el super le dice q herede el cmoportamiento o sea los numeros nombres, y agrego cn el this. el costo envio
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
        return super.mostrarInfo() + " costo de envio es: " + this.CostoEnvio;
    }
    
}

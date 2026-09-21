public class ProductoFisico extends Producto{
    private int costroEnvio;

    public ProductoFisico(String nombre, int precioBase, int stock, int costroEnvio) {
        super(nombre, precioBase, stock);
        this.costroEnvio = costroEnvio;
    }

    @Override
    public int calcularPrecioFinal() {
        return this.getPrecioBase() + this.getCostoEnvio();
    }

    public int getCostoEnvio(){
        return this.costroEnvio;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + ". *Costo de envio: $" + this.getCostoEnvio() + " (EL PRECIO FINAL SERIA DE: $" + this.calcularPrecioFinal() + ")";
    }

    
}

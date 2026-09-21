public class ProductoDigital extends Producto{
    private int descuento;
    private String plataforma;

    public ProductoDigital(String nombre, int precioBase, int stock, int descuento, String plataforma) {
        super(nombre, precioBase, stock);
        this.descuento = descuento;
        this.plataforma = plataforma;
    }

    @Override
    public int calcularPrecioFinal() {
        return this.getPrecioBase() - ((this.getPrecioBase() * this.getDecuento()) / 100);
    }
    
    public int getDecuento(){
        return this.descuento;
    }

    public String getPlataforma(){
        return this.plataforma;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " La plataforma es: " + this.getPlataforma() + " El descuento es del %" + this.getDecuento() + " El precio final es de: $" + this.calcularPrecioFinal();
    }
}

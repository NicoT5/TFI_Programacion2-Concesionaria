public class Auto extends Vehiculo {

    private TipoCarroceria carroceria;

    public Auto() {
    }

    public Auto(String numeroChasis, String marca, String modelo, int anio, String color, double precioBase, int kilometraje, TipoCarroceria carroceria) {
        super(numeroChasis, marca, modelo, anio, color, precioBase, kilometraje);
        this.carroceria = carroceria;
    }

    public TipoCarroceria getCarroceria() { 
        return carroceria; 
    }
    public void setCarroceria(TipoCarroceria carroceria) { 
        this.carroceria = carroceria; 
    }

    @Override
    public double calcularPrecioFinal() {
        // Los autos nuevos tienen un 10% de gastos de patentamiento/flete
        if (getEstado() == EstadoVehiculo.NUEVO) {
            return getPrecioBase() * 1.10;
        }
        return getPrecioBase();
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Carrocería: " + carroceria;
    }
}

public class Camioneta extends Vehiculo {

    private TipoCarroceria carroceria; // Ej: PICKUP o SUV
    private boolean es4x4;

    public Camioneta() {
    }

    public Camioneta(String numeroChasis, String marca, String modelo, int anio, String color, double precioBase, int kilometraje, TipoCarroceria carroceria, boolean es4x4) {
        super(numeroChasis, marca, modelo, anio, color, precioBase, kilometraje);
        this.carroceria = carroceria;
        this.es4x4 = es4x4;
    }

    public TipoCarroceria getCarroceria() { 
        return carroceria; 
    }
    public void setCarroceria(TipoCarroceria carroceria) {
        this.carroceria = carroceria; 
    }

    public boolean isEs4x4() { 
        return es4x4; 
    }
    public void setEs4x4(boolean es4x4) { 
        this.es4x4 = es4x4; 
    }

    @Override
    public double calcularPrecioFinal() {
        // Si es 4x4 suma un 15% al precio base
        if (es4x4) {
            return getPrecioBase() * 1.15;
        }
        return getPrecioBase();
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Carrocería: " + carroceria + " - Tracción: " + (es4x4 ? "4x4" : "4x2");
    }
}
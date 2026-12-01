public class Moto extends Vehiculo {

    private String estiloMoto; // Ej: Urbana, Enduro, Scooter, Pista
    private int cilindrada;

    public Moto() {
    }

    public Moto(String numeroChasis, String marca, String modelo, int anio, String color, double precioBase, int kilometraje, String estiloMoto, int cilindrada) {
        super(numeroChasis, marca, modelo, anio, color, precioBase, kilometraje);
        this.estiloMoto = estiloMoto;
        this.cilindrada = cilindrada;
    }

    public String getEstiloMoto() {
        return estiloMoto; 
    }
    public void setEstiloMoto(String estiloMoto) { 
        this.estiloMoto = estiloMoto; 
    }

    public int getCilindrada() { 
        return cilindrada; 
    }
    public void setCilindrada(int cilindrada) { 
        this.cilindrada = cilindrada; 
    }

    @Override
    public double calcularPrecioFinal() {
        // Motos de más de 250cc pagan un 8% adicional
        if (cilindrada > 250) {
            return getPrecioBase() * 1.08;
        }
        return getPrecioBase();
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Estilo: " + estiloMoto + " - Cilindrada: " + cilindrada + "cc";
    }
}
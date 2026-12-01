public abstract class Vehiculo implements Vendible {

    private String numeroChasis;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private double precioBase;
    private int kilometraje;

    public Vehiculo() {
    }

    public Vehiculo(String numeroChasis, String marca, String modelo, int anio, String color, double precioBase, int kilometraje) {
        this.numeroChasis = numeroChasis;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.precioBase = precioBase;
        this.kilometraje = kilometraje;
    }

    // Método que usa el Enum según el kilometraje
    public EstadoVehiculo getEstado() {
        if (this.kilometraje == 0) {
            return EstadoVehiculo.NUEVO;
        } else {
            return EstadoVehiculo.USADO;
        }
    }

    // Método abstracto para obligar a las hijas a mostrar su dato propio
    public abstract String obtenerDetalleEspecifico();

    // Getters y Setters
    public String getNumeroChasis() { 
        return numeroChasis; 
    }
    public void setNumeroChasis(String numeroChasis) { 
        this.numeroChasis = numeroChasis; 
    }

    public String getMarca() { 
        return marca; 
    }
    public void setMarca(String marca) { 
        this.marca = marca; 
    }

    public String getModelo() { 
        return modelo; 
    }
    public void setModelo(String modelo) { 
        this.modelo = modelo; 
    }

    public int getAnio() { 
        return anio; 
    }
    public void setAnio(int anio) { 
        this.anio = anio; 
    }

    public String getColor() { 
        return color; 
    }
    public void setColor(String color) { 
        this.color = color; 
    }

    public double getPrecioBase() { 
        return precioBase; 
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase; 
    }

    public int getKilometraje() {
        return kilometraje; 
    }
    public void setKilometraje(int kilometraje) { 
        this.kilometraje = kilometraje; 
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) 
            return true;
        if (obj == null || getClass() != obj.getClass()) 
            return false;
        Vehiculo otro = (Vehiculo) obj;
        return this.numeroChasis.equalsIgnoreCase(otro.numeroChasis);
    }

    @Override
    public int hashCode() {
        return this.numeroChasis.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "[" + getEstado() + "] " + marca + " " + modelo + " (" + anio + ") - Color: " + color +
               " - Chasis: " + numeroChasis + " - Km: " + kilometraje + " - " + obtenerDetalleEspecifico();
    }
}
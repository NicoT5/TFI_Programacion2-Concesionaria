import java.util.ArrayList;
import java.util.List;

public class Repositorio<T> {

    private List<T> lista;

    public Repositorio() {
        this.lista = new ArrayList<>();
    }

    public void agregar(T item) throws VehiculoException {
        if (lista.contains(item)) {
            throw new VehiculoException("Ya existe un registro con ese identificador.");
        }
        lista.add(item);
    }

    public void eliminar(T item) throws VehiculoException {
        if (!lista.contains(item)) {
            throw new VehiculoException("No se encontró el registro que intenta eliminar.");
        }
        lista.remove(item);
    }

    public List<T> listar() {
        return lista;
    }

    public int cantidad() {
        return lista.size();
    }
}
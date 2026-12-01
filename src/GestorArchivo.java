import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivo {

    public static void guardar(List<Vehiculo> vehiculos, String nombreArchivo) throws IOException {
        FileWriter fw = new FileWriter(nombreArchivo);
        BufferedWriter bw = new BufferedWriter(fw);

        for (Vehiculo v : vehiculos) {
            String datosComunes = v.getNumeroChasis() + ";" +
                                  v.getMarca() + ";" +
                                  v.getModelo() + ";" +
                                  v.getAnio() + ";" +
                                  v.getColor() + ";" +
                                  v.getPrecioBase() + ";" +
                                  v.getKilometraje();

            if (v instanceof Auto) {
                Auto a = (Auto) v;
                bw.write("AUTO;" + datosComunes + ";" + a.getCarroceria());
            } else if (v instanceof Camioneta) {
                Camioneta c = (Camioneta) v;
                bw.write("CAMIONETA;" + datosComunes + ";" + c.getCarroceria() + ";" + c.isEs4x4());
            } else if (v instanceof Moto) {
                Moto m = (Moto) v;
                bw.write("MOTO;" + datosComunes + ";" + m.getEstiloMoto() + ";" + m.getCilindrada());
            }
            bw.newLine();
        }

        bw.close();
    }

    public static List<Vehiculo> leer(String nombreArchivo) throws IOException {
        List<Vehiculo> lista = new ArrayList<>();
        File archivo = new File(nombreArchivo);

        if (!archivo.exists()) {
            return lista;
        }

        FileReader fr = new FileReader(archivo);
        BufferedReader br = new BufferedReader(fr);
        String linea;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty()) {
                continue;
            }

            String[] datos = linea.split(";");
            String tipo = datos[0];
            String chasis = datos[1];
            String marca = datos[2];
            String modelo = datos[3];
            int anio = Integer.parseInt(datos[4]);          // Uso de Wrapper Integer
            String color = datos[5];
            double precio = Double.parseDouble(datos[6]);   // Uso de Wrapper Double
            int km = Integer.parseInt(datos[7]);            // Uso de Wrapper Integer

            if (tipo.equals("AUTO")) {
                TipoCarroceria carroceria = TipoCarroceria.valueOf(datos[8]);
                lista.add(new Auto(chasis, marca, modelo, anio, color, precio, km, carroceria));

            } else if (tipo.equals("CAMIONETA")) {
                TipoCarroceria carroceria = TipoCarroceria.valueOf(datos[8]);
                boolean es4x4 = Boolean.parseBoolean(datos[9]); // Uso de Wrapper Boolean
                lista.add(new Camioneta(chasis, marca, modelo, anio, color, precio, km, carroceria, es4x4));

            } else if (tipo.equals("MOTO")) {
                String estilo = datos[8];
                int cilindrada = Integer.parseInt(datos[9]);
                lista.add(new Moto(chasis, marca, modelo, anio, color, precio, km, estilo, cilindrada));
            }
        }

        br.close();
        return lista;
    }
}


package gestores;

import modelos.Consulta;
import modelos.Mascota;
import modelos.Veterinario;
import excepciones.CostoInvalidoException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class GestorConsultas {
    private HashMap<Integer, Consulta> consultaPorId;
    private ArrayList<Consulta> listaConsultas;
    private int contadorId;

    public GestorConsultas() {
        consultaPorId = new HashMap<>();
        listaConsultas = new ArrayList<>();
        contadorId = 1;
    }

    public void agregar(String fecha, String motivo, String diagnostico,
                        double costo, Mascota mascota, Veterinario veterinario)
            throws CostoInvalidoException {
        Consulta c = new Consulta(contadorId++, fecha, motivo,
                                  diagnostico, costo, mascota, veterinario);
        consultaPorId.put(c.getId(), c);
        listaConsultas.add(c);
    }

    public Consulta buscarPorId(int id) {
        return consultaPorId.get(id);
    }

    public ArrayList<Consulta> buscarPorMascota(String nombreMascota) {
        ArrayList<Consulta> resultados = new ArrayList<>();
        for (Consulta c : listaConsultas) {
            if (c.getMascota().getNombre().toLowerCase()
                 .contains(nombreMascota.toLowerCase()))
                resultados.add(c);
        }
        return resultados;
    }

    public boolean actualizar(int id, String fecha, String motivo,
                               String diagnostico, double costo)
            throws CostoInvalidoException {
        Consulta c = consultaPorId.get(id);
        if (c == null) return false;
        c.setFecha(fecha);
        c.setMotivo(motivo);
        c.setDiagnostico(diagnostico);
        c.setCosto(costo);
        return true;
    }

    public boolean eliminar(int id) {
        Consulta c = consultaPorId.remove(id);
        if (c == null) return false;
        listaConsultas.remove(c);
        return true;
    }

    public void ordenarPorFecha() {
        listaConsultas.sort(Comparator.comparing(Consulta::getFecha));
    }

    public ArrayList<Consulta> getLista() { return listaConsultas; }
}

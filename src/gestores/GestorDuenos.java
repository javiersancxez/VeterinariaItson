
package gestores;

import modelos.Dueno;
import java.util.ArrayList;
import java.util.HashMap;

public class GestorDuenos {
    private HashMap<Integer, Dueno> duenoPorId;
    private ArrayList<Dueno> listaDuenos;
    private int contadorId;

    public GestorDuenos() {
        duenoPorId = new HashMap<>();
        listaDuenos = new ArrayList<>();
        contadorId = 1;
    }

    public void agregar(String nombre, String telefono, String direccion) {
        Dueno d = new Dueno(contadorId++, nombre, telefono, direccion);
        duenoPorId.put(d.getId(), d);
        listaDuenos.add(d);
    }

    public Dueno buscarPorId(int id) {
        return duenoPorId.get(id);
    }

    public ArrayList<Dueno> buscarPorNombre(String nombre) {
        ArrayList<Dueno> resultados = new ArrayList<>();
        for (Dueno d : listaDuenos) {
            if (d.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                resultados.add(d);
        }
        return resultados;
    }

    public boolean actualizar(int id, String nombre, String telefono, String direccion) {
        Dueno d = duenoPorId.get(id);
        if (d == null) return false;
        d.setNombre(nombre);
        d.setTelefono(telefono);
        d.setDireccion(direccion);
        return true;
    }

    public boolean eliminar(int id) {
        Dueno d = duenoPorId.remove(id);
        if (d == null) return false;
        listaDuenos.remove(d);
        return true;
    }

    public ArrayList<Dueno> getLista() { return listaDuenos; }

    public void ordenarPorNombre() {
        listaDuenos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
    }
}

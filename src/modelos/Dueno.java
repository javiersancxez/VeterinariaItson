
package modelos;

import java.util.ArrayList;

public class Dueno extends Persona{
    private int id;
    private String direccion;
    private ArrayList<Mascota> mascotas;

    public Dueno(int id, String nombre, String telefono, String direccion) {
        super(nombre, telefono);
        this.id = id;
        this.direccion = direccion;
        this.mascotas = new ArrayList<>();
    }

    public void registrarMascota(Mascota mascota) {
        mascotas.add(mascota);
    }

    public boolean eliminarMascota(int idMascota) {
        return mascotas.removeIf(m -> m.getId() == idMascota);
    }

    public int getId() { return id; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public ArrayList<Mascota> getMascotas() { return mascotas; }

    @Override
    public String toString() {
        return id + " | " + getNombre() + " | " + getTelefono() + " | " + direccion;
    }
}

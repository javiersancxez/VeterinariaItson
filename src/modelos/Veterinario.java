
package modelos;

public class Veterinario extends Persona{
     private int id;
    private String especialidad;
    private String contrasena;

    public Veterinario(int id, String nombre, String telefono,
                       String especialidad, String contrasena) {
        super(nombre, telefono);
        this.id = id;
        this.especialidad = especialidad;
        this.contrasena = contrasena;
    }

    public boolean login(String contrasenaIngresada) {
        return this.contrasena.equals(contrasenaIngresada);
    }

    public int getId() { return id; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public String toString() {
        return id + " | Dr. " + getNombre() + " | " + especialidad;
    }
}

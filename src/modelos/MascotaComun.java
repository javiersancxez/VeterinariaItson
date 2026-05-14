
package modelos;

import excepciones.EdadInvalidaException;
import excepciones.PesoInvalidoException;

public class MascotaComun extends Mascota {
    private String raza;

    public MascotaComun(int id, String nombre, int edad, double peso, String raza)
            throws EdadInvalidaException, PesoInvalidoException {
        super(id, nombre, edad, peso);
        this.raza = raza;
    }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    @Override
    public String generarDiagnostico() {
        return "Mascota común (" + raza + "): aplicar protocolo estándar de revisión.";
    }

    @Override
    public String toString() {
        return super.toString() + " | Raza: " + raza + " [Común]";
    }
}

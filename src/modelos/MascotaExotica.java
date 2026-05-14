
package modelos;

import excepciones.EdadInvalidaException;
import excepciones.EspecieNoPermitidaException;
import excepciones.PesoInvalidoException;
import java.util.Set;

public class MascotaExotica extends Mascota {
    private String especie;

    // Especies permitidas en la clínica (uso de Set)
    private static final Set<String> ESPECIES_PERMITIDAS = Set.of(
        "iguana", "loro", "conejo", "hamster", "serpiente", "tortuga", "ferret"
    );

    public MascotaExotica(int id, String nombre, int edad, double peso, String especie)
            throws EdadInvalidaException, PesoInvalidoException, EspecieNoPermitidaException {
        super(id, nombre, edad, peso);
        setEspecie(especie);
    }

    public String getEspecie() { return especie; }

    public void setEspecie(String especie) throws EspecieNoPermitidaException {
        if (!ESPECIES_PERMITIDAS.contains(especie.toLowerCase())) {
            throw new EspecieNoPermitidaException(
                "La especie '" + especie + "' no está permitida en esta clínica."
            );
        }
        this.especie = especie;
    }

    public static Set<String> getEspeciesPermitidas() {
        return ESPECIES_PERMITIDAS;
    }

    @Override
    public String generarDiagnostico() {
        return "Mascota exótica (" + especie + "): requiere atención especializada.";
    }

    @Override
    public String toString() {
        return super.toString() + " | Especie: " + especie + " [Exótica]";
    }
}

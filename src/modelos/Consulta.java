
package modelos;

import excepciones.CostoInvalidoException;

public class Consulta {
    private int id;
    private String fecha;
    private String motivo;
    private String diagnostico;
    private double costo;
    private Mascota mascota;
    private Veterinario veterinario;

    public Consulta(int id, String fecha, String motivo,
                    String diagnostico, double costo,
                    Mascota mascota, Veterinario veterinario)
            throws CostoInvalidoException {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        setCosto(costo);
        this.mascota = mascota;
        this.veterinario = veterinario;
    }

    public int getId() { return id; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    public double getCosto() { return costo; }
    public Mascota getMascota() { return mascota; }
    public Veterinario getVeterinario() { return veterinario; }

    public void setCosto(double costo) throws CostoInvalidoException {
        if (costo < 0)
            throw new CostoInvalidoException("El costo no puede ser negativo.");
        this.costo = costo;
    }

    @Override
    public String toString() {
        return id + " | " + fecha + " | " + mascota.getNombre()
             + " | " + veterinario.getNombre() + " | $" + costo;
    }
}

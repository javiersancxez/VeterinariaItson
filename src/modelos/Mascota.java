
package modelos;

import excepciones.PesoInvalidoException;
import excepciones.EdadInvalidaException;
import interfaces.Tratable;

public abstract class Mascota implements Tratable {
    private int id;
    private String nombre;
    private int edad;
    private double peso;

    public Mascota(int id, String nombre, int edad, double peso)
            throws EdadInvalidaException, PesoInvalidoException {
        this.id = id;
        this.nombre = nombre;
        setEdad(edad);
        setPeso(peso);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 50)
            throw new EdadInvalidaException("Edad inválida: " + edad);
        this.edad = edad;
    }

    public double getPeso() { return peso; }
    public void setPeso(double peso) throws PesoInvalidoException {
        if (peso <= 0)
            throw new PesoInvalidoException("El peso debe ser mayor a 0 kg.");
        this.peso = peso;
    }

    @Override
    public String toString() {
        return id + " | " + nombre + " | " + edad + " años | " + peso + " kg";
    }
}

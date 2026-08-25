
package proyectofinal;

public class Piloto extends Persona{
    private boolean estado; // atributo propio del piloto
    
    public Piloto(String nombre, String apellido, int edad, String sexo, long id, long telefono) {
        super(nombre, apellido, edad, sexo, id, telefono);
        this.estado = true;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
}

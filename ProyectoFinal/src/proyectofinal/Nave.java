package proyectofinal;

import java.util.ArrayList;

public class Nave {

    private final int numero; // numero de la nave , el administrador lo asigna 
    private Usuario piloto; // se asocia con un piloto
    private String estado; // La nave esta en mantenimiento o disponible
    private int capacidad; // Numero de asientos excluyendo el piloto 
    private ArrayList<Persona> pasajeros; // permite la agregacion de pasajeros a una nave
    private int recorrido; // El recorrido de la nave 

    public Nave(int numero, Usuario piloto, String estado, int capacidad) {
        this.numero = numero;
        this.piloto = piloto;
        this.estado = estado;
        this.capacidad = capacidad;
        this.pasajeros = new ArrayList<Persona>();
        // Pone las posiciones en null , mientras no hayan pasajeros agregados 
        for (int i = 0; i < capacidad; i++) {
            pasajeros.add(null);
        }
        this.recorrido = 0;
    }

    public int getNumero() {
        return numero;
    }

    public Usuario getPiloto() {
        return piloto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getRecorrido() {
        return recorrido;
    }

    public void setRecorrido(int recorrido) {
        this.recorrido = recorrido;
    }

    public ArrayList<Persona> getPasajeros() {
        return pasajeros;
    }

    public void setPasajeros(ArrayList<Persona> pasajeros) {
        this.pasajeros = pasajeros;
    }

    @Override
    public String toString() {
        return "Nave numero= " + numero + ", piloto=" + piloto.getPersona().getNombre() + ", estado=" + estado + ", capacidad=" + capacidad + ';';
    }
// Metodo para editar una nave 

    public Boolean editNave(Usuario piloto, int capacidad, String estado) {
        try {
            this.piloto = piloto;
            this.capacidad = capacidad;
            this.estado = estado;

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // metodo de agregar Pasajeros
    public boolean agregarPasajero(Persona pasajero, int posicion) {
        if (pasajeros.get(posicion) != null) {
            return false;
        }
        pasajeros.add(posicion, pasajero);
        return true;
    }

// Metodo de buscar Pasajeros 
    public Persona buscarPasajero(long id, Usuario usr) {
        Persona respuesta = null;
        if (usr.validacion(usr)) { // verificamos que sea un admin para buscar un pasajero
            for (Persona persona : pasajeros) {
                if (persona.getId() == id) {
                    respuesta = persona;
                }
            }
            if (respuesta != null) {
                System.out.println("Pasajero " + respuesta.getNombre() + " " + respuesta.getApellido() + " ELIMINADO");
            } else {
                System.out.println("Pasajero no encontrado");
            }
        } else {
            System.out.println("Usted NO puede realizar esta accioin");
        }

        return respuesta;

    }
    
    //  metodo para eliminar pasajeros
    public void deletePasajero(long id, Usuario usr) {
        Persona eliminado = this.buscarPasajero(id, usr);
        boolean respuesta = pasajeros.remove(eliminado);

        System.out.println(respuesta ? ("Pasajero " + eliminado.getNombre() + " " + "fue eliminado") : "Pasajero no encontrado");
    }

}

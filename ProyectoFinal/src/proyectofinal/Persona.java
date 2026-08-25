package proyectofinal;

public class Persona {

    private String nombre;
    private String apellido;
    private int edad;
    private String sexo;
    private long id;
    private long telefono;
    

    public Persona(String nombre, String apellido, int edad, String sexo, long id, long telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.sexo = sexo;
        this.id = id;
        this.telefono = telefono;
        
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public String getSexo() {
        return sexo;
    }

    public long getId() {
        return id;
    }

    public long getTelefono() {
        return telefono;
    }
    
    
    

}

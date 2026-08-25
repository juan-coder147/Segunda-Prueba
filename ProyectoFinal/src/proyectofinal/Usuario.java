
package proyectofinal;



public class Usuario{
    private Persona persona ; // Es una persona , osea una asociacio
    private String nombreUsuario;  // nombre del usuario
    private String password; // cpontraseña del usuario
    private String rol;      // El rol del usuario 

    public Usuario(Persona persona, String nombreUsuario, String password, String rol ) {
        this.persona = persona;
        this.nombreUsuario = nombreUsuario;
        this.password = password;
        this.rol = rol;
    }
    // Metodo que valida que sea un usuario 
    public boolean validacion(Usuario usr){
        if (usr.getRol().equalsIgnoreCase("admin")) {
            return true;
        }else{
            return false;
        }
         
    }

    public Persona getPersona() {
        return persona;
    }
    
    public String getUsuario() {
        return nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }
    
    
    
    
}

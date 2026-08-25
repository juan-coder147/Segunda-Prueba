package proyectofinal;

import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class MainProyectoFinal {

    public static ArrayList<Usuario> pilotos = new ArrayList<>();
    public static ArrayList<Nave> flota = new ArrayList<>();
    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static ArrayList<Viaje> viajes = new ArrayList<>();
    
    public static void main(String[] args) {


        Persona dos = new Persona("piloto 2", "P 2", 12, "Femenino", 13, 131);
        Persona one = new Persona("messi", "andres", 12, "Masculino", 12, 121);
        usuarios.add(new Usuario(one, "piloto1", "Piloto1", "piloto"));
        usuarios.add(new Usuario(dos, "piloto2", "Piloto2", "piloto"));
        pilotos.add(usuarios.get(0));
        pilotos.add(usuarios.get(1));
        
        
        

        Persona admin = new Persona("Super", "Usuario", 30, "Masculino", 123, 312);
        usuarios.add(new Usuario(admin, "admin", "super", "admin"));
//        Usuario adm = new Usuario(admin, "admin", "super", "admin");




        Persona alex = new Persona("alex", "joseph", 17, "Masculino", 123, 312);
        Persona camila = new Persona("laura", "camila", 17, "femenino", 321, 312);
        Persona juan = new Persona("Juan", "Manuel", 17, "Masculino", 456, 312);
        
        usuarios.add(new Usuario(alex, "usr1", "usr1", "pasajero"));
        usuarios.add(new Usuario(camila, "usr2", "usr2", "pasajero"));
        usuarios.add(new Usuario(juan, "usr3", "usr3", "pasajero"));

        flota.add(new Nave(1, pilotos.get(0), "Disponible", 8));
        flota.add(new Nave(2, pilotos.get(0), "Disponible", 20));
        flota.add(new Nave(3, pilotos.get(0), "Disponible", 20));
        flota.add(new Nave(4, pilotos.get(0), "Disponible", 20));

        viajes.add(new Viaje("Florencia", "Bogota", flota.get(0), 55));
        viajes.add(new Viaje("Florencia", "Medellin", flota.get(1), 80));
        viajes.add(new Viaje("Cali", "Bogota", flota.get(1), 20));  
        
        System.out.println(flota.get(0).agregarPasajero(alex, 0));
        System.out.println(flota.get(0).agregarPasajero(camila, 1));
        System.out.println(flota.get(0).agregarPasajero(juan, 2));

//        flota.get(0).deletePasajero(321, adm);

//        flota.get(0).buscarPasajero(321);

// aqui inicaliza la interface grafica
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GUI.Login ventana = new GUI.Login(usuarios);
                ventana.setVisible(true);
            }
        });

    }

    public static void buscarFlota(long id, ArrayList<Nave> flota, Usuario usr) {
        Persona encontrado = null;
        for (Nave nave : flota) {
            encontrado = nave.buscarPasajero(id, usr);
            if (encontrado != null) {
                System.out.println("Pasajero " + encontrado.getNombre() + " encontrado en flota: " + nave.getNumero());
                break;
            }
        }
    }
    
    
}

package proyectofinal;

public class Viaje {

    private String origen;  // De donde sale
    private String destino; // A donde llega
    private Nave nave;      // La nave que viaja
    private int distancia;  // Distancia 
    private int costo;      // Costo 

    public Viaje(String origen, String destino, Nave nave, int distancia) {
        this.origen = origen;
        this.destino = destino;
        this.nave = nave;
        this.distancia = distancia;
        this.costo = (nave.getCapacidad() == 20 ? 1000 * distancia : 1200 * distancia);
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Nave getNave() {
        return nave;
    }

    public void setNave(Nave nave) {
        this.nave = nave;
    }

    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public String recorrer(String destino, Nave nave, Usuario usr) {
        String respuesta = "";
        if (usr.validacion(usr)) {
            int kilometros = 0;

            if (nave.getEstado().equalsIgnoreCase("mantenimiento")) {
                respuesta = "La nave no puede viajar porque esta en MANTENIMIENTO";
                return respuesta;
            }

            if (nave.getRecorrido() >= 180) {
                respuesta = "La nave no puede hacer mas recorridos por hoy";
            } else {
                if (nave.getRecorrido() + kilometros > 180) {
                    respuesta = "Excede los Kilometros por dia";
                } else {
                    nave.setRecorrido(nave.getRecorrido() + kilometros);
                    respuesta = "esta nave a recorrido " + nave.getRecorrido();

                }
            }

        }
        return respuesta;
    }

    

}

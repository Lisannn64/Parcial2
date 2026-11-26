
package PPMisiones;

public class AgenciaEspacial {
    
    private int id;
    private String nombre;
    private String paisOrigen;
    private int anioFundacion;
    private String emailContacto;

    public AgenciaEspacial() {
    }

    
    
    public AgenciaEspacial(int id, String nombre, String paisOrigen, int anioFundacion, String emailContacto) {
        this.id = id;
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        this.anioFundacion = anioFundacion;
        this.emailContacto = emailContacto;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public String getEmailContacto() {
        return emailContacto;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public void setAnioFundacion(int anioFundacion) {
        this.anioFundacion = anioFundacion;
    }

    public void setEmailContacto(String emailContacto) {
        this.emailContacto = emailContacto;
    }
    
    
    
    public String toString(){
        return nombre + " (" + paisOrigen+ ")";
    }
}

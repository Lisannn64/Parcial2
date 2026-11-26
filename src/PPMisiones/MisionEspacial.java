package PPMisiones;

public abstract class MisionEspacial {

    private int idMision;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracionDias;
    private AgenciaEspacial agencia;

    public MisionEspacial() {
    }

    public MisionEspacial(int idMision, String nombre, String destino, double presupuesto, int duracionDias, AgenciaEspacial agencia) {
        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionDias = duracionDias;
        this.agencia = agencia;
    }

    public int getIdMision() {
        return idMision;
    }

    public void setIdMision(int idMision) {
        this.idMision = idMision;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public AgenciaEspacial getAgencia() {
        return agencia;
    }

    public void setAgencia(AgenciaEspacial agencia) {
        this.agencia = agencia;
    }

    
    
    public abstract String getTipoMision();
    
    public abstract String getDetalleEspecifico();
}


package PPMisiones;

public class MisionNoTripulada extends MisionEspacial{
    private TipoDispositivo tipoDispositivo;

    public MisionNoTripulada() {
    }

    public MisionNoTripulada(TipoDispositivo tipoDispositivo, int idMision, String nombre, String destino, double presupuesto, int duracionDias, AgenciaEspacial agencia) {
        super(idMision, nombre, destino, presupuesto, duracionDias, agencia);
        this.tipoDispositivo = tipoDispositivo;
    }

    
    
    @Override
    public String getTipoMision() {
        return "No tripulada";
        
    }

    @Override
    public String getDetalleEspecifico() {
        if (tipoDispositivo == null){
            return "No especificado";
        }
        return "Dispositivo: " + String.valueOf(tipoDispositivo);
    }

    public TipoDispositivo getTipoDispositivo() {
        return tipoDispositivo;
    }

    public void setTipoDispositivo(TipoDispositivo tipoDispositivo) {
        this.tipoDispositivo = tipoDispositivo;
    }
    
    
}

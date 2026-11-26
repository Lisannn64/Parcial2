
package PPMisiones;

public class MisionTripulada extends MisionEspacial{
    
    private int cantidadAstronautas;

    

    public MisionTripulada() {
    }

    public MisionTripulada(int cantidadAstronautas, int idMision, String nombre, String destino, double presupuesto, int duracionDias, AgenciaEspacial agencia) {
        super(idMision, nombre, destino, presupuesto, duracionDias, agencia);
        this.cantidadAstronautas = cantidadAstronautas;
    }
    
    

    @Override
    public String getTipoMision() {
        return "Tripulada";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Astronautas: " + cantidadAstronautas;
    }

    public int getCantidadAstronautas() {
        return cantidadAstronautas;
    }

    public void setCantidadAstronautas(int cantidadAstronautas) {
        this.cantidadAstronautas = cantidadAstronautas;
    }
    
    
}

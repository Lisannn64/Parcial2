
package PPMisiones;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestorMisiones {

    private List<MisionEspacial> misiones;
    private List<AgenciaEspacial> agencias;

    public GestorMisiones() {
        this.misiones = new ArrayList<>();
        this.agencias = new ArrayList<>();
    }

    public void cargarAgencias() throws IOException {
        LectorAgencias lector = new LectorAgencias();
        this.agencias = lector.cargarAgencias();
    }

    public List<AgenciaEspacial> getAgencias() {
        return agencias;
    }

    public List<MisionEspacial> getMisiones() {
        return misiones;
    }
    
    private void validarMision(MisionEspacial mision) throws MisionException {
        if (mision == null) {
            throw new MisionException("La mision no puede ser nula.");
        }
        if (mision.getIdMision() <= 0) {
            throw new MisionException("El ID de la mision debe ser mayor a cero.");
        }
        if (mision.getNombre() == null || mision.getNombre().trim().isEmpty()) {
            throw new MisionException("El nombre de la mision no puede estar vacio.");
        }
        if (mision.getDestino() == null || mision.getDestino().trim().isEmpty()) {
            throw new MisionException("El destino de la mision no puede estar vacio.");
        }
        if (mision.getPresupuesto() <= 0) {
            throw new MisionException("El presupuesto debe ser mayor a cero.");
        }
        if (mision.getDuracionDias() <= 0) {
            throw new MisionException("La duracion en dias debe ser mayor a cero.");
        }
        if (mision.getAgencia() == null) {
            throw new MisionException("Debe seleccionar una agencia espacial.");
        }
    }

    public boolean agregarMision(MisionEspacial mision) {
        if (mision == null) {
            return false;
        }
        if (buscarPorId(mision.getIdMision()) != null) {
            return false;
        }
        misiones.add(mision);
        return true;
    }

    public MisionEspacial buscarPorId(int idMision) {
        for (int i = 0; i < misiones.size(); i++) {
            MisionEspacial actual = misiones.get(i);
            if (actual.getIdMision() == idMision) {
                return actual;
            }
        }
        return null;
    }

    public boolean eliminarMision(int idMision) {
        for (int i = 0; i < misiones.size(); i++) {
            MisionEspacial actual = misiones.get(i);
            if (actual.getIdMision() == idMision) {
                misiones.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public double calcularPresupuestoTotal(){
        double total = 0;
        for(int i = 0; i < misiones.size(); i++){
            MisionEspacial actual = misiones.get(i);
            total = total + actual.getPresupuesto();
        }
        return total;
    }
    
    public boolean modificarMision(int idMision, MisionEspacial misionActualizada) {
        if (misionActualizada == null) {
            return false;
        }

        for (int i = 0; i < misiones.size(); i++) {
            MisionEspacial actual = misiones.get(i);
            if (actual.getIdMision() == idMision) {
                misionActualizada.setIdMision(idMision);
                misiones.set(i, misionActualizada);
                return true;
            }
        }
        return false;
    }
    
    public void esportarMisionesAltoPresupuesto(String rutaArchivo) throws IOException{
        double limite = 100000000;
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))){
            writer.write("MISIONES DE ALTO PRESUPUESTO (superior a 100M)");
            writer.newLine();
            
            for (int i = 0; i < misiones.size(); i++){
                MisionEspacial actual = misiones.get(i);
                if(actual.getPresupuesto() > limite){
                    writer.write("ID: " + actual.getIdMision()
                            + " | Nombre: " + actual.getNombre()
                            + " | Destino: " + actual.getDestino()
                            + " | Tipo: " + actual.getTipoMision()
                            + " | " + actual.getDetalleEspecifico()
                            + " | Presupuesto: " + actual.getPresupuesto()
                            + " | Duracion: " + actual.getDuracionDias() + " dias");
                    writer.newLine();
                }
            }
        }
    }
}
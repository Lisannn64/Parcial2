
package PPMisiones;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaMisionesJson {

    public void guardarMisiones(String rutaArchivo, List<MisionEspacial> misiones) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            writer.write("[");
            writer.newLine();

            for (int i = 0; i < misiones.size(); i++) {
                MisionEspacial m = misiones.get(i);
                AgenciaEspacial ag = m.getAgencia();

                writer.write("  {");
                writer.newLine();
                writer.write("    \"tipoMision\": \"" + escaparTexto(m.getTipoMision()) + "\",");
                writer.newLine();
                writer.write("    \"idMision\": " + m.getIdMision() + ",");
                writer.newLine();
                writer.write("    \"nombre\": \"" + escaparTexto(m.getNombre()) + "\",");
                writer.newLine();
                writer.write("    \"destino\": \"" + escaparTexto(m.getDestino()) + "\",");
                writer.newLine();
                writer.write("    \"presupuesto\": " + m.getPresupuesto() + ",");
                writer.newLine();
                writer.write("    \"duracionDias\": " + m.getDuracionDias() + ",");
                writer.newLine();

                if (m instanceof MisionTripulada) {
                    MisionTripulada mt = (MisionTripulada) m;
                    writer.write("    \"cantidadAstronautas\": " + mt.getCantidadAstronautas() + ",");
                    writer.newLine();
                    writer.write("    \"tipoDispositivo\": \"\",");
                    writer.newLine();
                } else if (m instanceof MisionNoTripulada) {
                    MisionNoTripulada mnt = (MisionNoTripulada) m;
                    String disp = "";
                    if (mnt.getTipoDispositivo() != null) {
                        disp = mnt.getTipoDispositivo().name();
                    }
                    writer.write("    \"cantidadAstronautas\": 0,");
                    writer.newLine();
                    writer.write("    \"tipoDispositivo\": \"" + escaparTexto(disp) + "\",");
                    writer.newLine();
                } else {
                    writer.write("    \"cantidadAstronautas\": 0,");
                    writer.newLine();
                    writer.write("    \"tipoDispositivo\": \"\",");
                    writer.newLine();
                }

                writer.write("    \"agencia\": {");
                writer.newLine();
                if (ag != null) {
                    writer.write("      \"id\": " + ag.getId() + ",");
                    writer.newLine();
                    writer.write("      \"nombre\": \"" + escaparTexto(ag.getNombre()) + "\",");
                    writer.newLine();
                    writer.write("      \"pais\": \"" + escaparTexto(ag.getPaisOrigen()) + "\",");
                    writer.newLine();
                    writer.write("      \"anioFundacion\": " + ag.getAnioFundacion() + ",");
                    writer.newLine();
                    writer.write("      \"email\": \"" + escaparTexto(ag.getEmailContacto()) + "\"");
                    writer.newLine();
                } else {
                    writer.write("      \"id\": 0,");
                    writer.newLine();
                    writer.write("      \"nombre\": \"\",");
                    writer.newLine();
                    writer.write("      \"pais\": \"\",");
                    writer.newLine();
                    writer.write("      \"anioFundacion\": 0,");
                    writer.newLine();
                    writer.write("      \"email\": \"\"");
                    writer.newLine();
                }
                writer.write("    }");
                writer.newLine();

                if (i < misiones.size() - 1) {
                    writer.write("  },");
                } else {
                    writer.write("  }");
                }
                writer.newLine();
            }

            writer.write("]");
            writer.newLine();
        }
    }

    public List<MisionEspacial> cargarMisiones(String rutaArchivo) throws IOException {
        List<MisionEspacial> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            return lista;
        }

        StringBuilder texto = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                texto.append(linea.trim());
            }
        }

        String json = texto.toString().trim();
        if (json.startsWith("[") && json.endsWith("]")) {
            json = json.substring(1, json.length() - 1).trim();
        }

        if (json.isEmpty()) {
            return lista;
        }

        String[] bloques = separarObjetosMision(json);

        for (int i = 0; i < bloques.length; i++) {
            String bloque = bloques[i].trim();
            if (bloque.startsWith("{")) {
                bloque = bloque.substring(1);
            }
            if (bloque.endsWith("}")) {
                bloque = bloque.substring(0, bloque.length() - 1);
            }

            String tipoMision = obtenerTexto(bloque, "tipoMision");
            int idMision = Integer.parseInt(obtenerValor(bloque, "idMision"));
            String nombre = obtenerTexto(bloque, "nombre");
            String destino = obtenerTexto(bloque, "destino");
            double presupuesto = Double.parseDouble(obtenerValor(bloque, "presupuesto"));
            int duracionDias = Integer.parseInt(obtenerValor(bloque, "duracionDias"));

            String bloqueAgencia = obtenerObjeto(bloque, "agencia");
            AgenciaEspacial agencia = null;
            if (!bloqueAgencia.isEmpty()) {
                int idAg = Integer.parseInt(obtenerValor(bloqueAgencia, "id"));
                String nombreAg = obtenerTexto(bloqueAgencia, "nombre");
                String paisAg = obtenerTexto(bloqueAgencia, "pais");
                int anioAg = Integer.parseInt(obtenerValor(bloqueAgencia, "anioFundacion"));
                String emailAg = obtenerTexto(bloqueAgencia, "email");
                if (idAg != 0 || !nombreAg.isEmpty()) {
                    agencia = new AgenciaEspacial(idAg, nombreAg, paisAg, anioAg, emailAg);
                }
            }

            if ("Tripulada".equalsIgnoreCase(tipoMision)) {
                int cantAstronautas = Integer.parseInt(obtenerValor(bloque, "cantidadAstronautas"));
                lista.add(new MisionTripulada(cantAstronautas, idMision, nombre, destino, presupuesto, duracionDias, agencia));
            } else {
                String dispTexto = obtenerTexto(bloque, "tipoDispositivo");
                TipoDispositivo disp = null;
                if (!dispTexto.isEmpty()) {
                    disp = TipoDispositivo.valueOf(dispTexto);
                }
                lista.add(new MisionNoTripulada(disp, idMision, nombre, destino, presupuesto, duracionDias, agencia));
            }
        }

        return lista;
    }

    private String[] separarObjetosMision(String json) {
        List<String> objetos = new ArrayList<>();
        int nivelLlaves = 0;
        boolean dentroComillas = false;
        int inicio = 0;

        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '"' && (i == 0 || json.charAt(i - 1) != '\\')) {
                dentroComillas = !dentroComillas;
            }
            if (!dentroComillas) {
                if (c == '{') {
                    nivelLlaves++;
                } else if (c == '}') {
                    nivelLlaves--;
                    if (nivelLlaves == 0) {
                        objetos.add(json.substring(inicio, i + 1).trim());
                        int siguienteComa = json.indexOf(",", i + 1);
                        if (siguienteComa != -1) {
                            inicio = siguienteComa + 1;
                            i = siguienteComa;
                        } else {
                            break;
                        }
                    }
                }
            }
        }

        return objetos.toArray(new String[0]);
    }

    private String obtenerObjeto(String bloque, String clave) {
        String buscar = "\"" + clave + "\"";
        int idxClave = bloque.indexOf(buscar);
        if (idxClave == -1) {
            return "";
        }
        int inicioLlave = bloque.indexOf("{", idxClave + buscar.length());
        if (inicioLlave == -1) {
            return "";
        }
        int finLlave = bloque.indexOf("}", inicioLlave);
        if (finLlave == -1) {
            return "";
        }
        return bloque.substring(inicioLlave + 1, finLlave);
    }

    private String obtenerTexto(String bloque, String clave) {
        String buscar = "\"" + clave + "\"";
        int inicioClave = bloque.indexOf(buscar);
        if (inicioClave == -1) {
            return "";
        }
        int dosPuntos = bloque.indexOf(":", inicioClave + buscar.length());
        int primeraComilla = bloque.indexOf("\"", dosPuntos + 1);
        int segundaComilla = bloque.indexOf("\"", primeraComilla + 1);
        if (primeraComilla == -1 || segundaComilla == -1) {
            return "";
        }
        return bloque.substring(primeraComilla + 1, segundaComilla);
    }

    private String obtenerValor(String bloque, String clave) {
        String buscar = "\"" + clave + "\"";
        int inicioClave = bloque.indexOf(buscar);
        if (inicioClave == -1) {
            return "0";
        }
        int dosPuntos = bloque.indexOf(":", inicioClave + buscar.length());
        int coma = bloque.indexOf(",", dosPuntos + 1);
        int llaveCierre = bloque.indexOf("}", dosPuntos + 1);

        int fin = -1;
        if (coma != -1 && llaveCierre != -1) {
            if (coma < llaveCierre) {
                fin = coma;
            } else {
                fin = llaveCierre;
            }
        } else if (coma != -1) {
            fin = coma;
        } else if (llaveCierre != -1) {
            fin = llaveCierre;
        }

        if (fin == -1) {
            return bloque.substring(dosPuntos + 1).trim();
        }
        return bloque.substring(dosPuntos + 1, fin).trim();
    }

    private String escaparTexto(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}

package PPMisiones;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class LectorAgencias {

    public List<AgenciaEspacial> cargarAgencias() throws IOException {
        List<AgenciaEspacial> agencias = new ArrayList<>();
        InputStream input = getClass().getResourceAsStream("/agencias.json");

        if (input == null) {
            throw new IOException("No se encontró agencias.json");
        }

        StringBuilder texto = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input))) {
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
            return agencias;
        }

        String[] bloques = json.split("\\},\\s*\\{");

        for (int i = 0; i < bloques.length; i++) {
            String bloque = bloques[i];
            if (bloque.startsWith("{")) {
                bloque = bloque.substring(1);
            }
            if (bloque.endsWith("}")) {
                bloque = bloque.substring(0, bloque.length() - 1);
            }

            int id = Integer.parseInt(obtenerValor(bloque, "id"));
            String nombre = obtenerTexto(bloque, "nombre");
            String pais = obtenerTexto(bloque, "pais");
            int anioFundacion = Integer.parseInt(obtenerValor(bloque, "anioFundacion"));
            String email = obtenerTexto(bloque, "email");

            agencias.add(new AgenciaEspacial(id, nombre, pais, anioFundacion, email));
        }
        return agencias;

    }
    
    private String obtenerTexto(String bloque, String clave) {
        String buscar = "\"" + clave + "\"";
        int inicioClave = bloque.indexOf(buscar);
        int dosPuntos = bloque.indexOf(":", inicioClave + buscar.length());
        int primeraComilla = bloque.indexOf("\"", dosPuntos + 1);
        int segundaComilla = bloque.indexOf("\"", primeraComilla + 1);
        return bloque.substring(primeraComilla + 1, segundaComilla);
    }

    private String obtenerValor(String bloque, String clave) {
        String buscar = "\"" + clave + "\"";
        int inicioClave = bloque.indexOf(buscar);
        int dosPuntos = bloque.indexOf(":", inicioClave + buscar.length());
        int coma = bloque.indexOf(",", dosPuntos + 1);

        if (coma == -1) {
            return bloque.substring(dosPuntos + 1).trim();
        }
        return bloque.substring(dosPuntos + 1, coma).trim();
    }
}

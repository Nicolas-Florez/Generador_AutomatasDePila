package Modelo;

import java.util.*;
import java.util.regex.*;

public class ParserLenguaje {

    public List<BloquePatron> parsear(String patron) throws Exception {
        List<BloquePatron> bloques = new ArrayList<>();
        patron = patron.replaceAll("\\s+", "");
        
        Pattern p = Pattern.compile("(\\d)\\^(\\w+)");
        Matcher m = p.matcher(patron);
        
        while (m.find()) {
            char simbolo = m.group(1).charAt(0);
            String variable = m.group(2);
            bloques.add(new BloquePatron(simbolo, variable));
        }
        
        if (bloques.isEmpty()) {
            throw new Exception("No se pudo analizar el patrón. Use formato: 1^n 2^m ...");
        }
        
        return bloques;
    }

    public Map<String, String> parsearRestricciones(String restricciones) {
        Map<String, String> mapa = new HashMap<>();
        if (restricciones == null || restricciones.trim().isEmpty()) return mapa;
        
        String[] partes = restricciones.split(";");
        for (String parte : partes) {
            parte = parte.trim();
            if (parte.isEmpty()) continue;
            
            Pattern p = Pattern.compile("(\\w+)\\s*([><=]+)\\s*(.+)");
            Matcher m = p.matcher(parte);
            if (m.find()) {
                String var = m.group(1);
                String rest = m.group(2) + m.group(3);
                mapa.put(var, rest);
            }
        }
        
        return mapa;
    }
}

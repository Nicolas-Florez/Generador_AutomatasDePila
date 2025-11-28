package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.Map;

import Modelo.*;
import guru.nidi.graphviz.engine.*;
import guru.nidi.graphviz.model.*;
import guru.nidi.graphviz.parse.Parser;

import static guru.nidi.graphviz.model.Factory.*;

public class AutomataPanel extends JPanel {
    private PDA pda;
    private BufferedImage imagenGrafico;
    private JLabel labelImagen;

    public AutomataPanel() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1400, 1000));
        
        labelImagen = new JLabel();
        labelImagen.setHorizontalAlignment(JLabel.CENTER);
        labelImagen.setVerticalAlignment(JLabel.CENTER);
        add(labelImagen, BorderLayout.CENTER);
        
        // Configurar Graphviz para usar formato de imagen
        Graphviz.useEngine(new GraphvizV8Engine());
    }

    public void setPDA(PDA pda) {
        this.pda = pda;
        generarGrafico();
    }

    private void generarGrafico() {
        if (pda == null || pda.getEstados().isEmpty()) {
            labelImagen.setIcon(null);
            labelImagen.setText("<html><div style='text-align: center; padding: 50px; color: #DCDCDC;'>" +
                               "<h2>Genera un autómata para visualizar el diagrama</h2></div></html>");
            repaint();
            return;
        }

        try {
            String dotCode = generarCodigoDOT();
            imagenGrafico = renderizarGraphviz(dotCode);
            
            if (imagenGrafico != null) {
                // Escalar la imagen manteniendo la proporción
                BufferedImage imagenEscalada = escalarImagen(imagenGrafico);
                ImageIcon icon = new ImageIcon(imagenEscalada);
                labelImagen.setIcon(icon);
                labelImagen.setText("");
            } else {
                labelImagen.setIcon(null);
                labelImagen.setText("<html><div style='text-align: center; padding: 50px; color: #DC6C6C;'>" +
                                   "<h2>Error al generar el gráfico</h2>" +
                                   "<p>Verifica que Graphviz esté instalado correctamente</p></div></html>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            labelImagen.setIcon(null);
            labelImagen.setText("<html><div style='text-align: center; padding: 50px; color: #DC6C6C;'>" +
                               "<h2>Error: " + e.getMessage() + "</h2></div></html>");
        }
        
        repaint();
    }

    private String generarCodigoDOT() {
        StringBuilder dot = new StringBuilder();
        dot.append("digraph PDA {\n");
        dot.append("  rankdir=LR;\n");
        dot.append("  bgcolor=\"white\";\n");
        dot.append("  node [shape=circle, style=filled, fontname=\"Arial\", fontsize=12, fontcolor=\"black\"];\n");
        dot.append("  edge [fontname=\"Arial\", fontsize=10, color=\"black\", fontcolor=\"black\"];\n\n");
        
        // Crear nodo inicial invisible
        String estadoInicial = pda.getEstadoInicial();
        if (estadoInicial != null) {
            dot.append("  \"inicio\" [shape=point, style=invis];\n");
            dot.append("  \"inicio\" -> \"").append(estadoInicial).append("\" [style=bold, color=\"red\", penwidth=2.5];\n\n");
        }
        
        // Definir estados de aceptación
        Set<String> estadosAceptacion = pda.getEstadosAceptacion();
        for (String estado : estadosAceptacion) {
            dot.append("  \"").append(estado).append("\" [shape=doublecircle, fillcolor=\"lightgreen\", color=\"darkgreen\", penwidth=2.5, fontcolor=\"black\"];\n");
        }
        
        // Definir estados normales
        for (String estado : pda.getEstados()) {
            if (!estadosAceptacion.contains(estado)) {
                dot.append("  \"").append(estado).append("\" [fillcolor=\"lightblue\", color=\"blue\", penwidth=2, fontcolor=\"black\"];\n");
            }
        }
        dot.append("\n");
        
        // Agrupar transiciones por origen y destino
        Map<String, Map<String, List<String>>> transicionesAgrupadas = new HashMap<>();
        
        for (TransicionCompleta trans : pda.getTransicionesCompletas()) {
            String origen = trans.getEstadoOrigen();
            if (origen == null) {
                // Si no hay estado origen, intentar inferirlo
                origen = inferirEstadoOrigen(trans);
            }
            String destino = trans.getEstadoDestino();
            
            if (origen == null) continue;
            
            transicionesAgrupadas.putIfAbsent(origen, new HashMap<>());
            transicionesAgrupadas.get(origen).putIfAbsent(destino, new ArrayList<>());
            
            String etiqueta = generarEtiquetaTransicion(trans);
            transicionesAgrupadas.get(origen).get(destino).add(etiqueta);
        }
        
        // Generar aristas
        for (Map.Entry<String, Map<String, List<String>>> entryOrigen : transicionesAgrupadas.entrySet()) {
            String origen = entryOrigen.getKey();
            for (Map.Entry<String, List<String>> entryDestino : entryOrigen.getValue().entrySet()) {
                String destino = entryDestino.getKey();
                List<String> etiquetas = entryDestino.getValue();
                
                String etiquetaCompleta = String.join("\\n", etiquetas);
                
                // Escapar caracteres especiales
                etiquetaCompleta = etiquetaCompleta.replace("\"", "\\\"");
                
                if (origen.equals(destino)) {
                    // Auto-transición
                    dot.append("  \"").append(origen).append("\" -> \"").append(destino)
                       .append("\" [label=\"").append(etiquetaCompleta).append("\", dir=back, style=curved, color=\"black\", fontcolor=\"black\"];\n");
                } else {
                    dot.append("  \"").append(origen).append("\" -> \"").append(destino)
                       .append("\" [label=\"").append(etiquetaCompleta).append("\", color=\"black\", fontcolor=\"black\"];\n");
                }
            }
        }
        
        dot.append("}\n");
        return dot.toString();
    }

    private String inferirEstadoOrigen(TransicionCompleta trans) {
        // Si no hay estado origen, intentar inferirlo
        // Buscar transiciones que tengan la misma clave pero con estado origen conocido
        TransicionClave clave = trans.getClave();
        
        for (TransicionCompleta otra : pda.getTransicionesCompletas()) {
            if (otra.getClave().equals(clave) && otra.getEstadoOrigen() != null) {
                return otra.getEstadoOrigen();
            }
        }
        
        // Si no podemos inferirlo, usar el estado inicial como fallback
        // Esto puede no ser correcto, pero es mejor que null
        return pda.getEstadoInicial();
    }

    private String generarEtiquetaTransicion(TransicionCompleta trans) {
        TransicionClave clave = trans.getClave();
        TransicionAccion accion = trans.getAccion();
        
        String entrada = clave.getSimboloEntrada() == null ? "ε" : String.valueOf(clave.getSimboloEntrada());
        String etiqueta = clave.getPila() + "," + entrada + "," + clave.getTopePila() + 
                         " → " + accion.getOperacionPila();
        
        // Escapar caracteres especiales para DOT
        etiqueta = etiqueta.replace("\"", "\\\"");
        return etiqueta;
    }

    private BufferedImage renderizarGraphviz(String dotCode) throws IOException {
        try {
            Parser parser = new Parser();
            MutableGraph graph = parser.read(dotCode);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            
            // Renderizar con tamaño más apropiado (más ancho que alto para diagramas horizontales)
            Graphviz.fromGraph(graph.toImmutable())
                   .width(1600)
                   .height(1200)
                   .render(Format.PNG)
                   .toOutputStream(outputStream);
            
            byte[] imageBytes = outputStream.toByteArray();
            ByteArrayInputStream inputStream = new ByteArrayInputStream(imageBytes);
            
            javax.imageio.ImageIO.setUseCache(false);
            return javax.imageio.ImageIO.read(inputStream);
        } catch (Exception e) {
            System.err.println("Error al renderizar Graphviz: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    private BufferedImage escalarImagen(BufferedImage imagenOriginal) {
        if (imagenOriginal == null) return null;
        
        // Obtener el tamaño del panel disponible
        int anchoPanel = getWidth() > 0 ? getWidth() : 1400;
        int altoPanel = getHeight() > 0 ? getHeight() : 1000;
        
        // Calcular el tamaño manteniendo la proporción
        int anchoOriginal = imagenOriginal.getWidth();
        int altoOriginal = imagenOriginal.getHeight();
        
        double escalaAncho = (double) anchoPanel / anchoOriginal;
        double escalaAlto = (double) altoPanel / altoOriginal;
        double escala = Math.min(escalaAncho, escalaAlto); // Usar la escala más pequeña para mantener proporción
        
        // Asegurar que no se haga más grande que el original
        escala = Math.min(escala, 1.0);
        
        int nuevoAncho = (int) (anchoOriginal * escala);
        int nuevoAlto = (int) (altoOriginal * escala);
        
        // Crear la imagen escalada
        BufferedImage imagenEscalada = new BufferedImage(nuevoAncho, nuevoAlto, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imagenEscalada.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.drawImage(imagenOriginal, 0, 0, nuevoAncho, nuevoAlto, null);
        g2d.dispose();
        
        return imagenEscalada;
    }
}

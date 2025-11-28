package Control;

import Vista.MainView;
import Modelo.*;

import javax.swing.*;
import java.util.*;
import java.util.List;

public class MainController {

    private MainView view;
    private GeneradorPDA generador;
    private PDA pdaActual;

    public MainController(MainView view, GeneradorPDA generador) {
        this.view = view;
        this.generador = generador;
        initListeners();
    }

    private void initListeners() {
        view.btnAgregarSimbolo.addActionListener(e -> agregarSimbolo());
        view.btnGenerar.addActionListener(e -> generarPDA());
        view.btnSimular.addActionListener(e -> simularCadena());
        view.btnCargarDemo.addActionListener(e -> cargarDemo());
    }

    private void agregarSimbolo() {
        if (view.simbolosPanels.size() >= 3) {
            view.lblAdvertencia.setText("Máximo 3 símbolos permitidos");
            return;
        }
        
        view.lblAdvertencia.setText(" ");
        
        int indice = view.simbolosPanels.size();
        char simbolo = view.getSimbolosDisponibles()[indice];
        String variable = view.getVariables()[indice];
        
        MainView.SimboloPanel sp = new MainView.SimboloPanel(simbolo, variable);
        sp.btnEliminar.addActionListener(e -> eliminarSimbolo(sp));
        
        view.simbolosPanels.add(sp);
        view.panelSimbolos.add(sp);
        view.panelSimbolos.revalidate();
        view.panelSimbolos.repaint();
        
        actualizarRestricciones();
    }

    private void eliminarSimbolo(MainView.SimboloPanel sp) {
        view.panelSimbolos.remove(sp);
        view.simbolosPanels.remove(sp);
        view.panelSimbolos.revalidate();
        view.panelSimbolos.repaint();
        view.lblAdvertencia.setText(" ");
        
        actualizarRestricciones();
    }

    private void actualizarRestricciones() {
        view.panelRestricciones.removeAll();
        view.restriccionesPanels.clear();
        
        if (view.simbolosPanels.isEmpty()) {
            view.panelRestricciones.revalidate();
            view.panelRestricciones.repaint();
            return;
        }
        
        String[] variablesActivas = new String[view.simbolosPanels.size()];
        for (int i = 0; i < view.simbolosPanels.size(); i++) {
            variablesActivas[i] = view.simbolosPanels.get(i).getVariable();
        }
        
        for (String variable : variablesActivas) {
            MainView.RestriccionPanel rp = new MainView.RestriccionPanel(variablesActivas);
            rp.cmbVariable.setSelectedItem(variable);
            view.restriccionesPanels.add(rp);
            view.panelRestricciones.add(rp);
        }
        
        view.panelRestricciones.revalidate();
        view.panelRestricciones.repaint();
    }

    private void cargarDemo() {
        int idx = view.cmbDemos.getSelectedIndex();
        if (idx <= 0) {
            JOptionPane.showMessageDialog(view, 
                "Por favor selecciona un ejemplo de la lista.",
                "Selección requerida", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        AutomataDemo demo = AutomataDemo.obtenerDemos()[idx - 1];
        
        // Limpiar
        view.panelSimbolos.removeAll();
        view.simbolosPanels.clear();
        view.panelRestricciones.removeAll();
        view.restriccionesPanels.clear();
        
        // Cargar símbolos
        for (int i = 0; i < demo.getSimbolos().size(); i++) {
            char simbolo = demo.getSimbolos().get(i);
            String variable = view.getVariables()[i];
            
            MainView.SimboloPanel sp = new MainView.SimboloPanel(simbolo, variable);
            sp.btnEliminar.addActionListener(e -> eliminarSimbolo(sp));
            view.simbolosPanels.add(sp);
            view.panelSimbolos.add(sp);
        }
        
        view.panelSimbolos.revalidate();
        view.panelSimbolos.repaint();
        
        actualizarRestricciones();
        
        // Cargar restricciones
        for (int i = 0; i < demo.getRestricciones().size() && i < view.restriccionesPanels.size(); i++) {
            Restriccion r = demo.getRestricciones().get(i);
            MainView.RestriccionPanel rp = view.restriccionesPanels.get(i);
            
            rp.cmbVariable.setSelectedItem(r.getVariable());
            rp.cmbOperador.setSelectedItem(r.getOperador());
            rp.txtExpresion.setText(r.getExpresion());
        }
        
        JOptionPane.showMessageDialog(view, 
            "Ejemplo cargado: " + demo.getDescripcion(),
            "Ejemplo cargado", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void generarPDA() {
        try {
            if (view.simbolosPanels.isEmpty()) {
                throw new Exception("Necesitas agregar al menos un símbolo para generar el autómata");
            }
            
            List<Character> simbolos = new ArrayList<>();
            List<String> variables = new ArrayList<>();
            
            for (MainView.SimboloPanel sp : view.simbolosPanels) {
                simbolos.add(sp.getSimbolo());
                variables.add(sp.getVariable());
            }
            
            List<Restriccion> restricciones = new ArrayList<>();
            for (MainView.RestriccionPanel rp : view.restriccionesPanels) {
                String variable = (String) rp.cmbVariable.getSelectedItem();
                String operador = (String) rp.cmbOperador.getSelectedItem();
                String expresion = rp.txtExpresion.getText().trim();
                
                if (!expresion.isEmpty()) {
                    restricciones.add(new Restriccion(variable, operador, expresion));
                }
            }
            
            LenguajeDescriptor ld = new LenguajeDescriptor(simbolos, variables, restricciones);
            pdaActual = generador.generar(ld);
            
            view.actualizarTablaTransiciones(pdaActual);
            view.actualizarDiagrama(pdaActual);
            
            StringBuilder info = new StringBuilder();
            info.append("Autómata generado exitosamente\n\n");
            info.append("Estadísticas:\n");
            info.append("  Estados: ").append(pdaActual.getEstados().size()).append("\n");
            info.append("  Transiciones: ").append(pdaActual.getDelta().size()).append("\n");
            info.append("  Pilas: ").append(pdaActual.getNombresPilas()).append("\n");
            
            JOptionPane.showMessageDialog(view, info.toString(), 
                "Autómata generado", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, 
                "Error: " + ex.getMessage(),
                "Error al generar", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simularCadena() {
        if (pdaActual == null) {
            JOptionPane.showMessageDialog(view, 
                "Primero necesitas generar un autómata antes de simular.",
                "Autómata no generado", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String cadena = view.txtCadena.getText();
        SimuladorPDA simulador = new SimuladorPDA();
        List<String> trazas = new ArrayList<>();
        
        boolean acepta = simulador.acepta(pdaActual, cadena, trazas);
        
        StringBuilder sb = new StringBuilder();
        sb.append("Cadena: \"").append(cadena).append("\"\n");
        sb.append("Longitud: ").append(cadena.length()).append(" símbolos\n\n");
        
        if (acepta) {
            sb.append("Resultado: CADENA VÁLIDA");
        } else {
            sb.append("Resultado: CADENA NO VÁLIDA");
        }
        
        view.txtResultado.setText(sb.toString());
        view.txtResultado.setCaretPosition(0);
    }
}

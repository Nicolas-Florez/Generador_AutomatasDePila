package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;

import Modelo.*;

public class MainView extends JFrame {
    
    public JPanel panelSimbolos;
    public JButton btnAgregarSimbolo;
    public JLabel lblAdvertencia;
    public List<SimboloPanel> simbolosPanels = new ArrayList<>();
    
    public JPanel panelRestricciones;
    public List<RestriccionPanel> restriccionesPanels = new ArrayList<>();
    
    public JComboBox<String> cmbDemos;
    public JButton btnCargarDemo;
    
    public JButton btnGenerar;
    public JButton btnSimular;
    public JTextField txtCadena;
    public JTextArea txtResultado;
    public JTable tablaTransiciones;
    public AutomataPanel panelDiagrama;
    
    private static final char[] SIMBOLOS_DISPONIBLES = {'a', 'b', 'c'};
    private static final String[] VARIABLES = {"n", "m", "p"};

    public MainView() {
        super("Generador de Autómatas de Pila");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1500, 900);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 13));
        
        tabbedPane.addTab("Definición", crearPanelDefinicion());
        
        panelDiagrama = new AutomataPanel();
        JScrollPane scrollDiagrama = new JScrollPane(panelDiagrama);
        tabbedPane.addTab("Diagrama", scrollDiagrama);
        
        tabbedPane.addTab("Transiciones", crearPanelTabla());
        tabbedPane.addTab("Simulación", crearPanelSimulacion());
        
        add(tabbedPane);
    }

    private JPanel crearPanelDefinicion() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panel demos
        JPanel panelDemos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelDemos.setBorder(BorderFactory.createTitledBorder("Ejemplos de Autómatas"));
        
        AutomataDemo[] demos = AutomataDemo.obtenerDemos();
        String[] nombresDemos = new String[demos.length + 1];
        nombresDemos[0] = "-- Seleccione un ejemplo --";
        for (int i = 0; i < demos.length; i++) {
            nombresDemos[i + 1] = demos[i].getNombre();
        }
        
        cmbDemos = new JComboBox<>(nombresDemos);
        cmbDemos.setPreferredSize(new Dimension(500, 30));
        btnCargarDemo = new JButton("Cargar Ejemplo");
        btnCargarDemo.setFont(new Font("Arial", Font.PLAIN, 12));
        
        panelDemos.add(new JLabel("Ejemplos:"));
        panelDemos.add(cmbDemos);
        panelDemos.add(btnCargarDemo);
        
        // Panel símbolos
        JPanel seccionSimbolos = new JPanel(new BorderLayout());
        seccionSimbolos.setBorder(BorderFactory.createTitledBorder("Símbolos del Lenguaje (Máximo 3)"));
        
        panelSimbolos = new JPanel();
        panelSimbolos.setLayout(new BoxLayout(panelSimbolos, BoxLayout.Y_AXIS));
        JScrollPane scrollSimbolos = new JScrollPane(panelSimbolos);
        scrollSimbolos.setPreferredSize(new Dimension(900, 180));
        
        JPanel controlSimbolos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnAgregarSimbolo = new JButton("Agregar Símbolo");
        btnAgregarSimbolo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAdvertencia = new JLabel(" ");
        lblAdvertencia.setForeground(Color.RED);
        lblAdvertencia.setFont(new Font("Arial", Font.PLAIN, 12));
        
        controlSimbolos.add(btnAgregarSimbolo);
        controlSimbolos.add(lblAdvertencia);
        
        seccionSimbolos.add(scrollSimbolos, BorderLayout.CENTER);
        seccionSimbolos.add(controlSimbolos, BorderLayout.SOUTH);
        
        // Panel restricciones
        JPanel seccionRestricciones = new JPanel(new BorderLayout());
        seccionRestricciones.setBorder(BorderFactory.createTitledBorder("Restricciones"));
        
        JLabel lblAyuda = new JLabel("Operaciones válidas: 0, 2n, n+2, 3m, etc.");
        lblAyuda.setFont(new Font("Arial", Font.ITALIC, 11));
        lblAyuda.setForeground(Color.GRAY);
        
        panelRestricciones = new JPanel();
        panelRestricciones.setLayout(new BoxLayout(panelRestricciones, BoxLayout.Y_AXIS));
        JScrollPane scrollRestricciones = new JScrollPane(panelRestricciones);
        scrollRestricciones.setPreferredSize(new Dimension(900, 200));
        
        seccionRestricciones.add(lblAyuda, BorderLayout.NORTH);
        seccionRestricciones.add(scrollRestricciones, BorderLayout.CENTER);
        
        // Botón generar
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnGenerar = new JButton("Generar Autómata");
        btnGenerar.setFont(new Font("Arial", Font.BOLD, 16));
        btnGenerar.setPreferredSize(new Dimension(280, 50));
        btnGenerar.setBackground(new Color(70, 180, 70));
        btnGenerar.setForeground(Color.WHITE);
        btnGenerar.setOpaque(true);
        btnGenerar.setBorderPainted(false);
        btnGenerar.setFocusPainted(false);
        bottomPanel.add(btnGenerar);
        
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.add(seccionSimbolos);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(seccionRestricciones);
        
        panel.add(panelDemos, BorderLayout.NORTH);
        panel.add(contenido, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        tablaTransiciones = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"Pila", "Símbolo", "Tope", "Estado", "Operación"}
        ));
        tablaTransiciones.setFont(new Font("Monospaced", Font.PLAIN, 13));
        tablaTransiciones.setRowHeight(30);
        tablaTransiciones.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scroll = new JScrollPane(tablaTransiciones);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelSimulacion() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel topPanel = new JPanel(new BorderLayout(10, 5));
        JLabel lblCadena = new JLabel("Cadena de prueba:");
        topPanel.add(lblCadena, BorderLayout.WEST);
        txtCadena = new JTextField();
        txtCadena.setFont(new Font("Monospaced", Font.PLAIN, 16));
        topPanel.add(txtCadena, BorderLayout.CENTER);
        
        btnSimular = new JButton("Simular");
        btnSimular.setPreferredSize(new Dimension(120, 35));
        btnSimular.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(btnSimular, BorderLayout.EAST);
        
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Consolas", Font.PLAIN, 12));
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        return panel;
    }

    public void actualizarTablaTransiciones(PDA pda) {
        List<String[]> filas = new ArrayList<>();
        for (Map.Entry<TransicionClave, TransicionAccion> entry : pda.getDelta().entrySet()) {
            TransicionClave clave = entry.getKey();
            TransicionAccion accion = entry.getValue();
            filas.add(new String[]{
                clave.getPila(),
                clave.getSimboloEntrada() == null ? "ε" : String.valueOf(clave.getSimboloEntrada()),
                clave.getTopePila(),
                accion.getNuevoEstado(),
                accion.getOperacionPila()
            });
        }
        tablaTransiciones.setModel(new DefaultTableModel(
            filas.toArray(new String[0][]),
            new String[]{"Pila", "Símbolo", "Tope", "Estado", "Operación"}
        ));
    }

    public void actualizarDiagrama(PDA pda) {
        panelDiagrama.setPDA(pda);
        panelDiagrama.revalidate();
        panelDiagrama.repaint();
    }

    public char[] getSimbolosDisponibles() {
        return SIMBOLOS_DISPONIBLES;
    }

    public String[] getVariables() {
        return VARIABLES;
    }

    public static class SimboloPanel extends JPanel {
        public JLabel lblSimbolo;
        public JLabel lblVariable;
        public JButton btnEliminar;

        public SimboloPanel(char simbolo, String variable) {
            setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 2),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
            ));
            
            lblSimbolo = new JLabel("Símbolo: " + simbolo);
            lblSimbolo.setFont(new Font("Arial", Font.PLAIN, 14));
            
            lblVariable = new JLabel("Variable: " + variable);
            lblVariable.setFont(new Font("Arial", Font.PLAIN, 14));
            lblVariable.setForeground(new Color(70, 130, 180));
            
            btnEliminar = new JButton("Eliminar");
            btnEliminar.setFont(new Font("Arial", Font.PLAIN, 11));
            btnEliminar.setBackground(new Color(180, 70, 70));
            btnEliminar.setForeground(Color.WHITE);
            btnEliminar.setOpaque(true);
            btnEliminar.setBorderPainted(false);
            btnEliminar.setFocusPainted(false);
            
            add(lblSimbolo);
            add(lblVariable);
            add(Box.createHorizontalStrut(50));
            add(btnEliminar);
            
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        }

        public char getSimbolo() {
            return lblSimbolo.getText().charAt(lblSimbolo.getText().length() - 1);
        }

        public String getVariable() {
            String texto = lblVariable.getText();
            return texto.substring(texto.lastIndexOf(' ') + 1);
        }
    }

    public static class RestriccionPanel extends JPanel {
        public JComboBox<String> cmbVariable;
        public JComboBox<String> cmbOperador;
        public JTextField txtExpresion;

        public RestriccionPanel(String[] variablesDisponibles) {
            setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
            
            JLabel lblVar = new JLabel("Variable:");
            add(lblVar);
            cmbVariable = new JComboBox<>(variablesDisponibles);
            cmbVariable.setPreferredSize(new Dimension(80, 25));
            add(cmbVariable);
            
            JLabel lblOp = new JLabel("Operador:");
            add(lblOp);
            cmbOperador = new JComboBox<>(Restriccion.getOperadoresDisponibles());
            cmbOperador.setPreferredSize(new Dimension(70, 25));
            add(cmbOperador);
            
            JLabel lblExp = new JLabel("Expresión:");
            add(lblExp);
            txtExpresion = new JTextField(15);
            txtExpresion.setFont(new Font("Monospaced", Font.PLAIN, 13));
            add(txtExpresion);
            
            JLabel lblEjemplo = new JLabel("(ej: 0, 2n, n+2, 3m)");
            lblEjemplo.setFont(new Font("Arial", Font.ITALIC, 10));
            lblEjemplo.setForeground(new Color(80, 80, 80));
            add(lblEjemplo);
            
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        }
    }
}

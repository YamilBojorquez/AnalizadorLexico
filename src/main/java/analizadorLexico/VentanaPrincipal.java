package analizadorLexico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal {
    private JPanel panelPrincipal;
    private JTextArea areaCodigo;
    private JTextArea areaErrores;
    private JTable tablaLexemas;
    private JTable tablaSimbolos;
    private JButton btnAnalizar;

    private DefaultTableModel modeloLex;
    private DefaultTableModel modeloSim;

    public VentanaPrincipal() {
        // Inicializar modelo de Lexemas
        modeloLex = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloLex.addColumn("Lexema");
        modeloLex.addColumn("Componente Léxico");
        tablaLexemas.setModel(modeloLex);

        // Inicializar modelo de Símbolos
        modeloSim = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloSim.addColumn("Identificador");
        modeloSim.addColumn("Tipo");
        modeloSim.addColumn("Valor");
        modeloSim.addColumn("Posición");
        tablaSimbolos.setModel(modeloSim);

        btnAnalizar.addActionListener(e -> {
            analizarCodigo();
        });
    }

    private void analizarCodigo() {
        modeloLex.setRowCount(0);
        modeloSim.setRowCount(0);
        areaErrores.setText("");

        String input = areaCodigo.getText();
        DemoLexico lexer = new DemoLexico(new java.io.StringReader(input));

        // usamos un map para guardar NombreID -> [Tipo, Valor, Linea]
        java.util.Map<String, String[]> tablaSimbolosMap = new java.util.LinkedHashMap<>();

        String ultimoID = null;
        String ultimoTipo = "N/A"; // aqui guardamos int, float, etc
        boolean esperandoValor = false;

        try {
            Token t;
            while ((t = lexer.yylex()).getTokenType() != TokenConstant.EOF) {
                modeloLex.addRow(new Object[]{t.getLexeme(), t.getTokenType()});

                if (t.getTokenType() == TokenConstant.ERROR) {
                    areaErrores.append("Error léxico: '" + t.getLexeme() + "' en línea " + t.getLine() + "\n");
                }

                // detectar el tipo de dato
                if (t.getTokenType() == TokenConstant.PR_DATATYPE) {
                    ultimoTipo = t.getLexeme();
                }

                // detectar el identificador
                if (t.getTokenType() == TokenConstant.ID) {
                    ultimoID = t.getLexeme();
                    if (!tablaSimbolosMap.containsKey(ultimoID)) {
                        // guardamos con el tipo que capturamos arriba
                        tablaSimbolosMap.put(ultimoID, new String[]{ultimoTipo, "N/A", String.valueOf(t.getLine())});
                    }
                }

                // detectar el valor despues del ASSIGN
                else if (t.getTokenType() == TokenConstant.ASSIGN) {
                    esperandoValor = true;
                }
                else if (esperandoValor && (t.getTokenType() == TokenConstant.NUM || t.getTokenType() == TokenConstant.STRING_LITERAL || t.getTokenType() == TokenConstant.LITERAL_BOOL)) {
                    if (ultimoID != null && tablaSimbolosMap.containsKey(ultimoID)) {
                        String[] datos = tablaSimbolosMap.get(ultimoID);
                        datos[1] = t.getLexeme(); // actualizar valor
                    }
                    esperandoValor = false;
                }

                // resetear el tipo despues del punto y coma para la siguiente instruccion
                if (t.getTokenType() == TokenConstant.SYM_STRUCT && t.getLexeme().equals(";")) {
                    ultimoTipo = "N/A";
                }
            }

            // llenar la tabla visual con los datos finales
            for (java.util.Map.Entry<String, String[]> entry : tablaSimbolosMap.entrySet()) {
                String[] v = entry.getValue();
                modeloSim.addRow(new Object[]{entry.getKey(), v[0], v[1], v[2]});
            }

        } catch (Exception ex) {
            areaErrores.append("Error crítico: " + ex.getMessage());
        }
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }
}
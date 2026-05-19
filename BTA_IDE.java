import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.antlr.runtime.*;

public class BTA_IDE extends JFrame {

    private JTextArea areaCodigo;
    private JTextArea areaConsola;

    public BTA_IDE() {
        setTitle("BTA Analyzer IDE - Compiladores");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bgColor = new Color(30, 30, 30);
        Color fgColor = new Color(212, 212, 212);
        Color consoleBg = new Color(20, 20, 20);
        Color successColor = new Color(78, 201, 176);
        Font fontCode = new Font("Consolas", Font.PLAIN, 16);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(bgColor);

        areaCodigo = new JTextArea();
        areaCodigo.setBackground(bgColor);
        areaCodigo.setForeground(fgColor);
        areaCodigo.setCaretColor(Color.WHITE);
        areaCodigo.setFont(fontCode);
        areaCodigo.setMargin(new Insets(10, 10, 10, 10));
        
        areaCodigo.setText("public class PruebaBTA {\n" +
                           "    public void calcular() {\n" +
                           "        int base, altura, area, iterador;\n" +
                           "        base = 10;\n" +
                           "        altura = read();\n" +
                           "        area = base * altura;\n" +
                           "        \n" +
                           "        if (area > 50) {\n" +
                           "            iterador = 0;\n" +
                           "            while (iterador < 5) {\n" +
                           "                iterador = iterador + 1;\n" +
                           "            }\n" +
                           "        }\n" +
                           "    }\n" +
                           "}");

        JScrollPane scrollCodigo = new JScrollPane(areaCodigo);
        scrollCodigo.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY), 
                "Editor de Código (Java Subset)", 0, 0, fontCode, Color.GRAY));

        areaConsola = new JTextArea();
        areaConsola.setBackground(consoleBg);
        areaConsola.setForeground(successColor);
        areaConsola.setFont(new Font("Consolas", Font.BOLD, 14));
        areaConsola.setEditable(false);
        areaConsola.setMargin(new Insets(10, 10, 10, 10));
        
        JScrollPane scrollConsola = new JScrollPane(areaConsola);
        scrollConsola.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY), 
                "Terminal BTA (Resultados)", 0, 0, fontCode, Color.GRAY));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollCodigo, scrollConsola);
        splitPane.setDividerLocation(350);
        splitPane.setDividerSize(5);
        splitPane.setBorder(null);

        JPanel toolBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolBar.setBackground(new Color(45, 45, 45));
        
        JButton btnRun = new JButton("▶ Ejecutar BTA");
        btnRun.setBackground(new Color(14, 99, 156));
        btnRun.setForeground(Color.WHITE);
        btnRun.setFocusPainted(false);
        btnRun.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        btnRun.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarBTA();
            }
        });

        toolBar.add(btnRun);

        panelPrincipal.add(toolBar, BorderLayout.NORTH);
        panelPrincipal.add(splitPane, BorderLayout.CENTER);
        add(panelPrincipal);
    }

    private void ejecutarBTA() {
        areaConsola.setText("Iniciando Binding Time Analysis...\n");
        areaConsola.append("--------------------------------------------------\n");
        String codigo = areaCodigo.getText();

        try {
            ANTLRStringStream in = new ANTLRStringStream(codigo);
            gramaticaLexer lexer = new gramaticaLexer(in);
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            gramaticaParser parser = new gramaticaParser(tokens);
            
            parser.program();
            
            if(parser.logResultados.isEmpty()){
                areaConsola.append("No se detectaron asignaciones para analizar.\n");
            } else {
                for (String log : parser.logResultados) {
                    areaConsola.append("[OK] " + log + "\n");
                }
            }
            areaConsola.append("--------------------------------------------------\n");
            areaConsola.append("Análisis finalizado con éxito.\n");
            
        } catch (Exception ex) {
            areaConsola.setForeground(Color.RED);
            areaConsola.append("[ERROR] Fallo en la ejecución: " + ex.getMessage() + "\n");
            Timer timer = new Timer(2000, e -> areaConsola.setForeground(new Color(78, 201, 176)));
            timer.setRepeats(false);
            timer.start();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> {
            new BTA_IDE().setVisible(true);
        });
    }
}
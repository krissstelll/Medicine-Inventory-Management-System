package view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class FurnizuesitPanel extends JPanel {
    private JTable tabela;
    private DefaultTableModel modeliTabeles;
    private JTextField txtFurnizues;
    private JButton btnShto;
    private JButton btnFshij;

    // Ngjyrat Rozë
    private final Color ROZE_E_LEHTE = new Color(255, 240, 246);
    private final Color ROZE_MEDIUM = new Color(255, 182, 193);
    private final Color ROZE_E_ERRET = new Color(219, 112, 147);
    private final Color ROZE_HEADER = new Color(199, 21, 133);
    private final Color ROZE_JESHILE = new Color(255, 105, 180);

    public FurnizuesitPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(ROZE_E_LEHTE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        inicializoKomponentet();
    }

    private void inicializoKomponentet() {
        // Header
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(Color.WHITE);
        panelHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel lblTitulli = new JLabel("Menaxhimi i Furnizuesve");
        lblTitulli.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulli.setForeground(ROZE_E_ERRET);

        panelHeader.add(lblTitulli, BorderLayout.WEST);

        // Add supplier panel
        JPanel panelShto = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelShto.setBackground(Color.WHITE);
        panelShto.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel lblShto = new JLabel("Shto/Fshi Furnizues:");
        lblShto.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblShto.setForeground(ROZE_E_ERRET);

        txtFurnizues = new JTextField(25);
        txtFurnizues.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtFurnizues.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        btnShto = krijoButonStilizuar("Shto", ROZE_JESHILE);
        btnFshij = krijoButonStilizuar("Fshij", ROZE_JESHILE);


        panelShto.add(lblShto);
        panelShto.add(txtFurnizues);
        panelShto.add(btnShto);
        panelShto.add(btnFshij);

        // Table
        String[] kolonat = {"Furnizuesi", "Numri i Barnave"};
        modeliTabeles = new DefaultTableModel(kolonat, 0) {
            @Override
            public boolean isCellEditable(int rreshti, int kolona) {
                return false;
            }
        };

        tabela = new JTable(modeliTabeles);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabela.setRowHeight(40);
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabela.getTableHeader().setBackground(ROZE_HEADER);
        tabela.getTableHeader().setForeground(new Color(180, 14, 103));
        tabela.setSelectionBackground(new Color(255, 182, 193, 100));
        tabela.setGridColor(ROZE_MEDIUM);

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 2));

        JPanel panelPermbajtje = new JPanel(new BorderLayout(0, 10));
        panelPermbajtje.setBackground(ROZE_E_LEHTE);
        panelPermbajtje.add(panelShto, BorderLayout.NORTH);
        panelPermbajtje.add(scrollPane, BorderLayout.CENTER);

        add(panelHeader, BorderLayout.NORTH);
        add(panelPermbajtje, BorderLayout.CENTER);
    }

    private JButton krijoButonStilizuar(String teksti, Color ngjyra) {
        JButton btn = new JButton(teksti);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(ngjyra);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(ngjyra.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(ngjyra);
            }
        });

        return btn;
    }

    public void shfaqFurnizuesit(List<String> furnizuesit, Map<String, Integer> statistika) {
        modeliTabeles.setRowCount(0);
        for (String f : furnizuesit) {
            int numri = statistika.getOrDefault(f, 0);
            modeliTabeles.addRow(new Object[]{f, numri});
        }
    }

    public JTextField getTxtFurnizues() {
        return txtFurnizues;
    }

    public JButton getBtnShto() {
        return btnShto;
    }

    public JButton getBtnFshij() {
        return btnFshij;
    }

    public JTable getTabela() {
        return tabela;
    }
}

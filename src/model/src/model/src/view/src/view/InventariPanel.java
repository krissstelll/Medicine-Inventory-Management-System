package view;

import model.Barna;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class InventariPanel extends JPanel {
    private JTable tabela;
    private DefaultTableModel modeliTabeles;
    private JTextField txtKerko;
    private JButton btnKerko, btnRifre, btnFshij, btnEdit;

    // Ngjyrat Rozë
    private final Color ROZE_E_LEHTE = new Color(255, 240, 245);
    private final Color ROZE_MEDIUM = new Color(255, 182, 193);
    private final Color ROZE_E_ERRET = new Color(219, 112, 147);
    private final Color ROZE_FUSHIA = new Color(255, 20, 147);
    private final Color ROZE_HEADER = new Color(199, 21, 133);

    public InventariPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(ROZE_E_LEHTE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        inicializoKomponentet();
    }

    private void inicializoKomponentet() {
        // Header panel
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(Color.WHITE);
        panelHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel lblTitulli = new JLabel(" Inventari i Barnave");
        lblTitulli.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulli.setForeground(ROZE_E_ERRET);

        // Search panel
        JPanel panelKerko = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelKerko.setBackground(Color.WHITE);

        txtKerko = new JTextField(20);
        txtKerko.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtKerko.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        btnKerko = krijoButonStilizuar("Kërko", ROZE_FUSHIA);
        btnRifre = krijoButonStilizuar("Rifresko", ROZE_E_ERRET);

        JLabel lblKerko = new JLabel("Kërko: ");
        lblKerko.setForeground(ROZE_E_ERRET);
        lblKerko.setFont(new Font("Segoe UI", Font.BOLD, 13));

        panelKerko.add(lblKerko);
        panelKerko.add(txtKerko);
        panelKerko.add(btnKerko);
        panelKerko.add(btnRifre);

        panelHeader.add(lblTitulli, BorderLayout.WEST);
        panelHeader.add(panelKerko, BorderLayout.EAST);

        // Table
        String[] kolonat = {"ID", "Emri", "Kategoria", "Data Skadimit",
                "Furnizuesi", "Sasia", "Çmimi", "Statusi"};
        modeliTabeles = new DefaultTableModel(kolonat, 0) {
            @Override
            public boolean isCellEditable(int rreshti, int kolona) {
                return false;
            }
        };

        tabela = new JTable(modeliTabeles);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setRowHeight(35);
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(ROZE_HEADER);
        tabela.getTableHeader().setForeground(new Color(255, 20, 147));
        tabela.setSelectionBackground(new Color(255, 182, 193, 100));
        tabela.setGridColor(ROZE_MEDIUM);

        // Column renderer për ngjyra të statusit
        tabela.getColumnModel().getColumn(7).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabela, Object value,
                                                           boolean isSelected, boolean hasFocus, int rreshti, int kolona) {
                Component c = super.getTableCellRendererComponent(tabela, value,
                        isSelected, hasFocus, rreshti, kolona);
                String statusi = value.toString();
                if (statusi.contains("Skaduar")) {
                    c.setForeground(new Color(220, 20, 60)); // Crimson
                    setFont(getFont().deriveFont(Font.BOLD));
                } else if (statusi.contains("Skadon")) {
                    c.setForeground(new Color(255, 140, 0)); // DarkOrange
                    setFont(getFont().deriveFont(Font.BOLD));
                } else if (statusi.contains("Stok")) {
                    c.setForeground(new Color(255, 105, 180)); // HotPink
                    setFont(getFont().deriveFont(Font.BOLD));
                } else {
                    c.setForeground(new Color(34, 139, 34)); // ForestGreen
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 2));

        // Button panel
        JPanel panelButonat = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelButonat.setBackground(ROZE_E_LEHTE);

        btnEdit = krijoButonStilizuar("Modifiko", new Color(255, 105, 180));
        btnFshij = krijoButonStilizuar("Fshij", new Color(220, 20, 60));

        panelButonat.add(btnEdit);
        panelButonat.add(btnFshij);

        add(panelHeader, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelButonat, BorderLayout.SOUTH);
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

    public void shfaqBarnat(List<Barna> barnat) {
        modeliTabeles.setRowCount(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Barna b : barnat) {
            String statusi;
            if (b.eshteSkaduar()) {
                statusi = "Skaduar";
            } else if (b.afrohetSkadimi()) {
                statusi = "Skadon Shpejt";
            } else if (b.stokUlet()) {
                statusi = "Stok i Ulet";
            } else {
                statusi = "Ne Rregull";
            }

            modeliTabeles.addRow(new Object[]{
                    b.getId(),
                    b.getEmri(),
                    b.getKategoria(),
                    b.getDataSkadimit().format(formatter),
                    b.getFurnizuesi(),
                    b.getSasia(),
                    String.format("%.2f ALL", b.getCmimi()),
                    statusi
            });
        }
    }

    // Getters
    public JTable getTabela() { return tabela; }
    public JTextField getTxtKerko() { return txtKerko; }
    public JButton getBtnKerko() { return btnKerko; }
    public JButton getBtnRifre() { return btnRifre; }
    public JButton getBtnEdit() { return btnEdit; }
    public JButton getBtnFshij() { return btnFshij; }
}

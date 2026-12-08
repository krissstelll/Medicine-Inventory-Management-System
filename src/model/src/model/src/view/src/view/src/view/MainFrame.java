package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel panelKryesor;
    private CardLayout cardLayout;
    private JButton btnInventari, btnShtoBarnen, btnRaporte, btnFurnizuesit;

    // Ngjyrat Rozë
    private final Color ROZE_E_ERRET = new Color(219, 112, 147);      // PaleVioletRed
    private final Color ROZE_MEDIUM = new Color(255, 182, 193);       // LightPink
    private final Color ROZE_E_LEHTE = new Color(255, 240, 245);      // LavenderBlush
    private final Color ROZE_FUSHIA = new Color(255, 20, 147);        // DeepPink
    private final Color ROZE_HIRI = new Color(253, 231, 238);         // Rozë shumë e lehtë

    public MainFrame() {
        setTitle(" Sistemi i Menaxhimit të Barnave");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);

        inicializoKomponentet();
        setVisible(true);
    }

    private void inicializoKomponentet() {
        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(ROZE_E_ERRET);
        menuBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JMenu menuSistemi = krijoMenuStilizuar("Sistemi");
        JMenu menuNdihme = krijoMenuStilizuar("Ndihme");

        JMenuItem itemDil = new JMenuItem("Dil");
        itemDil.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuSistemi.add(itemDil);
        itemDil.addActionListener(e -> System.exit(0));

        JMenuItem itemRreth = new JMenuItem("Rreth");
        itemRreth.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuNdihme.add(itemRreth);
        itemRreth.addActionListener(e -> shfaqDialogRreth());

        menuBar.add(menuSistemi);
        menuBar.add(menuNdihme);
        setJMenuBar(menuBar);

        // Panel container
        JPanel panelContainer = new JPanel(new BorderLayout());
        panelContainer.setBackground(Color.WHITE);

        // Sidebar me ngjyra rozë
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(ROZE_E_ERRET);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Logo/Titulli
        JLabel lblLogo = new JLabel("Farmacia");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblLogo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

        // Butonat e navigimit me nuanca rozë
        btnInventari = krijoButonSidebar("Inventari", ROZE_FUSHIA);
        btnShtoBarnen = krijoButonSidebar("Shto Barne", new Color(255, 105, 180)); // HotPink
        btnRaporte = krijoButonSidebar("Raporte", new Color(199, 21, 133)); // MediumVioletRed
        btnFurnizuesit = krijoButonSidebar("Furnizuesit", new Color(255, 160, 200)); // PaleVioletRed

        sidebar.add(btnInventari);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnShtoBarnen);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnRaporte);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnFurnizuesit);
        sidebar.add(Box.createVerticalGlue());

        // Main content area
        cardLayout = new CardLayout();
        panelKryesor = new JPanel(cardLayout);
        panelKryesor.setBackground(ROZE_HIRI);

        panelContainer.add(sidebar, BorderLayout.WEST);
        panelContainer.add(panelKryesor, BorderLayout.CENTER);

        add(panelContainer);
    }

    private JMenu krijoMenuStilizuar(String teksti) {
        JMenu menu = new JMenu(teksti);
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return menu;
    }

    private JButton krijoButonSidebar(String teksti, Color ngjyra) {
        JButton btn = new JButton(teksti);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(ngjyra);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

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

    private void shfaqDialogRreth() {
        JOptionPane.showMessageDialog(this,
                "Sistemi i Menaxhimit të Barnave v1.0\n\n" +
                        "Nje sistem modern për menaxhimin e inventarit të barnave,\n" +
                        "gjurmimin e skadencave dhe raportimin e stokut.\n\n" +
                        "© 2026 Inventar Barnash",
                "Rreth Sistemit",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Getters
    public JPanel getPanelKryesor() { return panelKryesor; }
    public CardLayout getCardLayout() { return cardLayout; }
    public JButton getBtnInventari() { return btnInventari; }
    public JButton getBtnShtoBarnen() { return btnShtoBarnen; }
    public JButton getBtnRaporte() { return btnRaporte; }
    public JButton getBtnFurnizuesit() { return btnFurnizuesit; }
}

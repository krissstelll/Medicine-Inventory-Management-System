package view;

import javax.swing.*;
import java.awt.*;

/*
 * ═══════════════════════════════════════════════════════════════════════════
 * KLASA: ShtoBarnaPanel
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 *
 * Kjo klase perfaqeson panelin per shtimin e barnave te reja ne sistem.
 * Ofron nje forme interaktive me fushat e nevojshme per te regjistruar
 * te gjitha informacionet relevante te nje barne.
 * 
 * KOMPONENTET KRYESORE:
 * - Fushat e Tekstit: Per emrin, sasin dhe cmimin e barnes
 * - ComboBox: Per zgjedhjen e kategorise dhe furnizuesit
 * - Date Spinner: Per zgjedhjen e dates se skadimit
 * - Text Area: Per pershkrimin e detajuar te barnes
 * - Butonat: Per ruajtjen ose pastrimin e formes
 * 
 * VALIDIMI:
 * Te gjitha inputet validohen ne MainController perpara se te ruhen.
 * Forma ofron feedback vizual nepermjet ngjyrave dhe mesazheve.
 * 
 * DIZAJNI:
 * Forma perdor ngjyra roze per te krijuar nje nderface
 * moderne. Layout-i GridBag mundeson pozicionim te sakte te elementeve.
 * 
 * ARKITEKTURA MVC:
 * Ky eshte nje komponent View qe merr input nga perdoruesi dhe i dergon
 * te dhenat ne MainController per procesim dhe ruajtje ne model.
 * ═══════════════════════════════════════════════════════════════════════════
 */

public class ShtoBarnaPanel extends JPanel {
    // Komponentet e formes per input te te dhenave
    private JTextField txtEmri, txtSasia, txtCmimi;        // Fushat per input tekstual
    private JComboBox<String> cmbKategoria, cmbFurnizuesi; // Dropdown menus per zgjedhje
    private JSpinner spnData;                              // Spinner per zgjedhjen e dates
    private JTextArea txtPershkrimi;                       // Fushe e madhe per pershkrim
    private JButton btnRuaj, btnPastro;                    // Butonat per aksione

    // Paleta e ngjyrave roze per dizajn te qendrueshem
    private final Color ROZE_E_LEHTE = new Color(255, 240, 245);   // Sfond i lehte
    private final Color ROZE_MEDIUM = new Color(255, 182, 193);    // Borders dhe vija
    private final Color ROZE_E_ERRET = new Color(219, 112, 147);   // Tekste kryesore
    private final Color ROZE_FUSHIA = new Color(255, 20, 147);     // Akcente te forta
    private final Color ROZE_JESHILE = new Color(255, 105, 180);   // Butoni kryesor

    /*
     * KONSTRUKTORI
     * Inicializon panelin dhe thirret metoden qe krijon te gjithe elementet
     * vizuale te formes.
     */
    public ShtoBarnaPanel() {
        setLayout(new BorderLayout(10, 10));  // Layout me hapesira 10px
        setBackground(ROZE_E_LEHTE);          // Sfond roze i lehte
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding 20px

        // Thirrja e metodes qe nderton UI-ne
        inicializoKomponentet();
    }

    /*
     * METODA: inicializoKomponentet()
     * Krijon dhe organizon te gjithe elementet e formes duke perfshire
     * header-in, fushat e input-it dhe butonat e aksionit.
     */
    private void inicializoKomponentet() {
        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 1: Krijimi i Header-it (Titulli i Formes)
        // ─────────────────────────────────────────────────────────────────────
        JPanel panelHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelHeader.setBackground(Color.WHITE);  // Sfond i bardhe per kontrast
        panelHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 2),     // Border roze 2px
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));  // Padding i brendshem

        // Etiketa e titullit me font te madh dhe te dallueshme
        JLabel lblTitulli = new JLabel("Shto Barne te Re");
        lblTitulli.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulli.setForeground(ROZE_E_ERRET);  // Ngjyre roze e erret
        panelHeader.add(lblTitulli);

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 2: Krijimi i Panelait te Formes (Fushat e Input-it)
        // ─────────────────────────────────────────────────────────────────────
        JPanel panelForma = new JPanel(new GridBagLayout());  // Layout per pozicionim te sakte
        panelForma.setBackground(Color.WHITE);
        panelForma.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 2),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)));

        // GridBagConstraints per te kontrolluar pozicionin dhe madhesine e elementeve
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;  // Elementet zevendojne hapesiren horizontale
        gbc.insets = new Insets(10, 10, 10, 10);   // Hapesira 10px rreth cdo elementi

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 1: Emri i Barnes
        // Perdoruesi shkruan emrin e plote te barnes (p.sh. "Paracetamol 500mg")
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 0;  // Pozicioni: kolona 0, rreshti 0
        panelForma.add(krijoEtiket("Emri i Barnes:"), gbc);  // Etiketa majtas
        gbc.gridx = 1;  // Leviz ne kolonen 1
        txtEmri = krijoFusheTeksti();  // Krijon fushen e tekstit
        panelForma.add(txtEmri, gbc);  // Shton ne forme

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 2: Kategoria e Barnes
        // ComboBox me opsione te paracaktuara per kategorite e ndryshme
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 1;  // Rreshti 1
        panelForma.add(krijoEtiket("Kategoria:"), gbc);
        gbc.gridx = 1;
        String[] kategorite = {"Analgjetik", "Antibiotik", "Antiinflamator",
                "Vitamin", "Gastroprotektiv", "Antikoagulant", "Tjeter"};
        cmbKategoria = new JComboBox<>(kategorite);  // Krijon dropdown me kategorite
        cmbKategoria.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbKategoria.setBackground(Color.WHITE);
        cmbKategoria.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 1));
        panelForma.add(cmbKategoria, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 3: Data e Skadimit
        // JSpinner qe lejon zgjedhjen e dates nepermjet butonave +/-
        // Data fillestare vendoset si "neser" per te shmangur gabimet
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 2;  // Rreshti 2
        panelForma.add(krijoEtiket("Data e Skadimit:"), gbc);
        gbc.gridx = 1;

        // Llogarit daten e neserme si date fillestare
        java.util.Calendar cal = java.util.Calendar.getInstance();  // Merr daten e sotme
        cal.add(java.util.Calendar.DAY_OF_MONTH, 1);  // Shton 1 dite (neser)
        java.util.Date dataFillestare = cal.getTime();  // Konverton ne Date object

        // Krijon modelin e spinner-it me date fillestare "neser"
        SpinnerDateModel modeliData = new SpinnerDateModel(
                dataFillestare,  // Data fillestare
                null,            // Data minimale (pa kufizim)
                null,            // Data maksimale (pa kufizim)
                java.util.Calendar.DAY_OF_MONTH  // Njesia qe ndryshohet (dite)
        );
        spnData = new JSpinner(modeliData);
        // Editor per te shfaqur daten ne formatin dd/MM/yyyy
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spnData, "dd/MM/yyyy");
        spnData.setEditor(editor);
        spnData.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panelForma.add(spnData, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 4: Furnizuesi
        // ComboBox editabel qe lejon zgjedhjen ose shtimin e furnizuesve te rinj
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 3;  // Rreshti 3
        panelForma.add(krijoEtiket("Furnizuesi:"), gbc);
        gbc.gridx = 1;
        cmbFurnizuesi = new JComboBox<>();  // ComboBox bosh (mbushet nga controller)
        cmbFurnizuesi.setEditable(true);  // Lejon shkrimin e furnizuesve te rinj
        cmbFurnizuesi.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbFurnizuesi.setBackground(Color.WHITE);
        cmbFurnizuesi.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 1));
        panelForma.add(cmbFurnizuesi, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 5: Sasia
        // Fushe numerike per sasinë e barnes ne njesi (p.sh. 100 kuti)
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 4;  // Rreshti 4
        panelForma.add(krijoEtiket("Sasia:"), gbc);
        gbc.gridx = 1;
        txtSasia = krijoFusheTeksti();
        panelForma.add(txtSasia, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 6: Cmimi
        // Fushe per cmimin e barnes ne ALL (Lek Shqiptar)
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 5;  // Rreshti 5
        panelForma.add(krijoEtiket("Cmimi (ALL):"), gbc);
        gbc.gridx = 1;
        txtCmimi = krijoFusheTeksti();
        panelForma.add(txtCmimi, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // FUSHA 7: Pershkrimi
        // Text area e madhe per pershkrime te detajuara te barnes
        // Lejon line wrapping per te mbajtur tekstin brenda zones
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 6;  // Rreshti 6
        gbc.anchor = GridBagConstraints.NORTHWEST;  // Ankoron etiketen lart-majtas
        panelForma.add(krijoEtiket("Pershkrimi:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;  // Mbush te dyja drejtimet
        gbc.weighty = 1.0;  // Merr hapesiren vertikale te disponueshme

        txtPershkrimi = new JTextArea(4, 20);  // Text area 4 rreshta, 20 kolona
        txtPershkrimi.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPershkrimi.setLineWrap(true);        // Aktivizon line wrapping
        txtPershkrimi.setWrapStyleWord(true);   // Wrap ne kufij fjalesh (jo ne mes te fjales)
        txtPershkrimi.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        
        JScrollPane scrollPane = new JScrollPane(txtPershkrimi);  // Scroll per tekst te gjate
        scrollPane.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 1));
        panelForma.add(scrollPane, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 3: Butonat e Aksionit (Ruaj dhe Pastro)
        // ─────────────────────────────────────────────────────────────────────
        gbc.gridx = 0; gbc.gridy = 7;  // Rreshti 7 (fundi i formes)
        gbc.gridwidth = 2;  // Zevendojne 2 kolona
        gbc.weighty = 0;    // Pa hapesire vertikale ekstra
        gbc.fill = GridBagConstraints.NONE;  // Pa zevendesim te hapesires
        gbc.anchor = GridBagConstraints.CENTER;  // Te qendruara

        JPanel panelButonat = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelButonat.setBackground(Color.WHITE);

        // Butoni "Ruaj" - ngjyre roze 
        btnRuaj = krijoButonStilizuar("Ruaj Barnen", ROZE_JESHILE);
        // Butoni "Pastro" - ngjyre gri per te treguar veprimin sekondar
        btnPastro = krijoButonStilizuar("Pastro", new Color(169, 169, 169));

        panelButonat.add(btnRuaj);
        panelButonat.add(btnPastro);
        panelForma.add(panelButonat, gbc);

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 4: Asamblimi i Panelit Kryesor
        // Forma vendoset ne qender me padding horizontal per pamje me te mire
        // ─────────────────────────────────────────────────────────────────────
        add(panelHeader, BorderLayout.NORTH);  // Header ne krye

        // Wrapper panel per te qendruar formen ne ekran
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(ROZE_E_LEHTE);
        GridBagConstraints wrapperGbc = new GridBagConstraints();
        wrapperGbc.gridx = 0;
        wrapperGbc.gridy = 0;
        wrapperGbc.weightx = 1.0;  // Merr hapesiren horizontale
        wrapperGbc.weighty = 1.0;  // Merr hapesiren vertikale
        wrapperGbc.fill = GridBagConstraints.BOTH;
        wrapperGbc.insets = new Insets(10, 150, 10, 150);  // Padding 150px majtas/djathtas
        centerWrapper.add(panelForma, wrapperGbc);

        add(centerWrapper, BorderLayout.CENTER);  // Forma ne qender
    }

    /*
     * METODA NDIHMUESE: krijoEtiket()
     * Krijon nje etikte teksti (JLabel) me stil te unifikuar per te gjithe
     * etiketat e formes. Perdor font bold dhe ngjyre roze te erret.
     * 
     * @param teksti - Teksti qe do te shfaqet ne etikete
     * @return JLabel - Etiketa e stilizuar
     */
    private JLabel krijoEtiket(String teksti) {
        JLabel lbl = new JLabel(teksti);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));  // Font bold per te dalluar
        lbl.setForeground(ROZE_E_ERRET);  // Ngjyre roze e erret
        return lbl;
    }

    /*
     * METODA NDIHMUESE: krijoFusheTeksti()
     * Krijon nje fushe teksti (JTextField) me stil te unifikuar per te gjithe
     * fushat e input-it. Perdor border roze dhe padding te brendshem.
     * 
     * @return JTextField - Fusha e tekstit e stilizuar
     */
    private JTextField krijoFusheTeksti() {
        JTextField txt = new JTextField(20);  // 20 karaktere gjatesi
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 1),     // Border roze 1px
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));    // Padding i brendshem
        return txt;
    }

    /*
     * METODA NDIHMUESE: krijoButonStilizuar()
     * Krijon nje buton me ngjyre te personalizuar dhe efekt hover.
     * Butoni ndryshe ngjyre kur mouse kalon mbi te per feedback vizual.
     * 
     * @param teksti - Teksti i butonit
     * @param ngjyra - Ngjyra baze e butonit
     * @return JButton - Butoni i stilizuar me event listeners
     */
    private JButton krijoButonStilizuar(String teksti, Color ngjyra) {
        JButton btn = new JButton(teksti);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);  // Tekst i bardhe per kontrast
        btn.setBackground(ngjyra);       // Ngjyra e zgjedhur
        btn.setFocusPainted(false);      // Pa outline kur merr focus
        btn.setBorderPainted(false);     // Pa border default
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));  // Cursor si dore
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));  // Padding

        // ─────────────────────────────────────────────────────────────────────
        // Event listeners per efektin hover (ndryshe ngjyre ne mouse over)
        // ─────────────────────────────────────────────────────────────────────
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(ngjyra.darker());  // Erreson kur hyn mouse
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(ngjyra);  // Kthen ngjyren kur del mouse
            }
        });

        return btn;
    }

    /*
     * METODA PUBLIKE: pastroFormen()
     * Pastron te gjithe fushat e formes dhe i kthen ne gjendjen fillestare.
     * Perdoret pas ruajtjes se suksesshme ose kur perdoruesi klikon "Pastro".
     */
    public void pastroFormen() {
        txtEmri.setText("");                    // Pastro fushen e emrit
        cmbKategoria.setSelectedIndex(0);       // Zgjidh kategorine e pare
        txtSasia.setText("");                   // Pastro fushen e sasise
        txtCmimi.setText("");                   // Pastro fushen e cmimit
        txtPershkrimi.setText("");              // Pastro pershkrimin

        // ─────────────────────────────────────────────────────────────────────
        // Rivendos daten ne "neser" per te shmangur zgjedhje te gabuar
        // ─────────────────────────────────────────────────────────────────────
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 1);  // Neser
        spnData.setValue(cal.getTime());  // Vendos daten ne spinner
    }

    // ═════════════════════════════════════════════════════════════════════════
    // GETTER METHODS
    // Metoda qe kthejne referencat e komponenteve per t'u perdorur nga
    // MainController per te marre te dhenat dhe per te shtuar event listeners.
    // ═════════════════════════════════════════════════════════════════════════

    public JTextField getTxtEmri() { return txtEmri; }
    public JTextField getTxtSasia() { return txtSasia; }
    public JTextField getTxtCmimi() { return txtCmimi; }
    public JComboBox<String> getCmbKategoria() { return cmbKategoria; }
    public JComboBox<String> getCmbFurnizuesi() { return cmbFurnizuesi; }
    public JSpinner getSpnData() { return spnData; }
    public JTextArea getTxtPershkrimi() { return txtPershkrimi; }
    public JButton getBtnRuaj() { return btnRuaj; }
    public JButton getBtnPastro() { return btnPastro; }
}

package view;

import model.Barna;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/*
 * ════════════════════════════════════════════════════════════════════════
 * KLASA: RaportePanel
 * ════════════════════════════════════════════════════════════════════════
 * 
 * 
 * Kjo klase perfaqeson panelin kryesor te raporteve ne sistemin e menaxhimit
 * te barnave. Ajo shfaq tre lloje raportesh: skadencat, stokun e ulet dhe
 * statistikat e pergjithshme te inventarit.
 * 
 * KOMPONENTET KRYESORE:
 * - Tabela e Skadencave: Shfaq barne te skaduara dhe ato qe afrohen skadimit
 * - Tabela e Stokut: Shfaq barne me sasi te ulet ne inventar
 * - Statistikat: Shfaq raport tekstual me te dhena te detajuara
 * 
 * DIZAJNI:
 * Paneli perdor ngjyra roze per te krijuar nje nderface moderne.
 * Perdor JTabbedPane per te organizuar tre kategorite e raporteve ne tabsa
 * te ndara qe perdoruesi mund t'i navigoje lehte.
 * 
 * ARKITEKTURA MVC:
 * Ky eshte nje komponent View qe merr te dhena nga modeli (BarnaManager) 
 * dhe i shfaq ato ne forme vizuale. Kontrollohet nga MainController.
 * ═══════════════════════════════════════════════════════════════════════════
 */

public class RaportePanel extends JPanel {
    // Komponentet kryesore te UI-se
    private JTable tabelaSkadenca, tabelaStoku;           // Tabelat per shfaqjen e te dhenave
    private DefaultTableModel modeliSkadenca, modeliStoku; // Modelet e tabelave qe mbajne te dhenat
    private JTextArea txtStatistika;                       // Fusha tekstuale per statistikat
    private JButton btnGjenero;                            // Butoni per te rifreskuar raportet

    // Paleta e ngjyrave roze per dizajn te qendrueshem
    private final Color ROZE_E_LEHTE = new Color(255, 240, 245);  // Sfond i lehte per panelin kryesor
    private final Color ROZE_MEDIUM = new Color(255, 182, 193);   // Per border dhe grid lines
    private final Color ROZE_E_ERRET = new Color(219, 112, 147);  // Per tekstet kryesore
    private final Color ROZE_HEADER = new Color(199, 21, 133);    // Per header-at e tabelave
    private final Color ROZE_FUSHIA = new Color(255, 20, 147);    // Per butonat aktive

    /*
     * KONSTRUKTORI
     * Inicializon panelin me parametra baze dhe therret metoden qe krijon
     * te gjithe komponentet vizuale te panelin.
     */
    public RaportePanel() {
        setLayout(new BorderLayout(10, 10));  // Layout me hapesira 10px midis komponenteve
        setBackground(ROZE_E_LEHTE);          // Sfond roze i lehte per te gjithe panelin
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding 20px nga te gjitha anet
        
        // Thirrja e metodes qe krijon te gjithe UI-ne
        inicializoKomponentet();
    }

    /*
     * METODA: inicializoKomponentet()
     * Krijon dhe organizon te gjithe komponentet vizuale te panelin duke perfshire
     * header-in, tabelat dhe zonen e statistikave.
     */
    private void inicializoKomponentet() {
        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 1: Krijimi i Header-it (Pjesa e Siperme)
        // ─────────────────────────────────────────────────────────────────────
        JPanel panelHeader = new JPanel(new BorderLayout());  // Panel horizontal per titullin dhe butonin
        panelHeader.setBackground(Color.WHITE);                // Sfond i bardhe per kontrast
        panelHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZE_MEDIUM, 2),     // Border roze 2px
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));  // Padding i brendshem 15px

        // Krijimi i etiketes se titullit me madhesi dhe ngjyre te pershtatsme
        JLabel lblTitulli = new JLabel("Raporte dhe Statistika");
        lblTitulli.setFont(new Font("Segoe UI", Font.BOLD, 24));  // Font 24px bold per te qene i dukshem
        lblTitulli.setForeground(ROZE_E_ERRET);                    // Ngjyre roze e erret per kontrast

        // ─────────────────────────────────────────────────────────────────────
        // Krijimi i butonit per rifreskimin e raporteve
        // ─────────────────────────────────────────────────────────────────────
        btnGjenero = krijoButonStilizuar("Rifresko Raportet", ROZE_FUSHIA);

        // Shtimi i komponenteve ne header: titulli majtas, butoni djathtas
        panelHeader.add(lblTitulli, BorderLayout.WEST);
        panelHeader.add(btnGjenero, BorderLayout.EAST);

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 2: Krijimi i Tabbed Pane (Tabs per kategori te ndryshme)
        // ─────────────────────────────────────────────────────────────────────
        JTabbedPane tabbedPane = new JTabbedPane();  // Container qe mban tabsa te shumefishta
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));  // Font per titujt e tabsave
        tabbedPane.setBackground(ROZE_E_LEHTE);  // Sfond roze per tabs
        tabbedPane.setForeground(ROZE_E_ERRET);  // Ngjyre teksti per tabs

        // ─────────────────────────────────────────────────────────────────────
        // TAB 1: Tabela e Skadencave
        // Shfaq te gjitha barnet qe jane skaduar ose afrohen skadimit
        // ─────────────────────────────────────────────────────────────────────
        String[] kolSkadencat = {"Emri", "Kategoria", "Data Skadimit", "Furnizuesi", "Sasia", "Statusi"};
        // Krijimi i modelit te tabeles me kolona te definuara dhe pa mundesi editimi
        modeliSkadenca = new DefaultTableModel(kolSkadencat, 0) {
            @Override
            public boolean isCellEditable(int rreshti, int kolona) { 
                return false;  // Asnje qelize nuk mund te editorohet nga perdoruesi
            }
        };
        
        // Krijimi i tabeles me stil te personalizuar
        tabelaSkadenca = krijoTabeleStilizuar(modeliSkadenca);
        JScrollPane scrollSkadenca = new JScrollPane(tabelaSkadenca);  // Scroll pane per navigim ne rreshta te shume
        scrollSkadenca.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 2));  // Border roze 2px

        // Panel qe mban tabelen me padding
        JPanel panelSkadenca = new JPanel(new BorderLayout());
        panelSkadenca.setBackground(Color.WHITE);
        panelSkadenca.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelSkadenca.add(scrollSkadenca);

        // ─────────────────────────────────────────────────────────────────────
        // TAB 2: Tabela e Stokut te Ulet
        // Shfaq barne qe kane sasi nen kufirin minimal (20 njesi)
        // ─────────────────────────────────────────────────────────────────────
        String[] kolStoku = {"Emri", "Kategoria", "Sasia", "Furnizuesi", "Statusi"};
        modeliStoku = new DefaultTableModel(kolStoku, 0) {
            @Override
            public boolean isCellEditable(int rreshti, int kolona) { 
                return false;  // Te dhenat jane vetem per lexim
            }
        };
        
        tabelaStoku = krijoTabeleStilizuar(modeliStoku);
        JScrollPane scrollStoku = new JScrollPane(tabelaStoku);
        scrollStoku.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 2));

        JPanel panelStoku = new JPanel(new BorderLayout());
        panelStoku.setBackground(Color.WHITE);
        panelStoku.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelStoku.add(scrollStoku);

        // ─────────────────────────────────────────────────────────────────────
        // TAB 3: Statistikat ne Format Tekstual
        // Shfaq permbledhje te detajuar te inventarit me numra dhe kategorira
        // ─────────────────────────────────────────────────────────────────────
        txtStatistika = new JTextArea();
        txtStatistika.setFont(new Font("Consolas", Font.PLAIN, 13));  // Font monospace per alignment te mire
        txtStatistika.setEditable(false);  // Vetem per lexim, jo per editim
        txtStatistika.setBackground(new Color(255, 250, 250));  // Sfond roze shume i lehte
        txtStatistika.setForeground(ROZE_E_ERRET);  // Tekst me ngjyre roze te erret
        txtStatistika.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));  // Padding 20px
        
        JScrollPane scrollStats = new JScrollPane(txtStatistika);  // Scroll per tekst te gjate
        scrollStats.setBorder(BorderFactory.createLineBorder(ROZE_MEDIUM, 2));

        // ─────────────────────────────────────────────────────────────────────
        // Shtimi i te tre tabsave ne TabbedPane me tituj pershkrues
        // ─────────────────────────────────────────────────────────────────────
        tabbedPane.addTab("Skadencat", panelSkadenca);       // Tab per skadencat
        tabbedPane.addTab("Stoku i Ulet", panelStoku);       // Tab per stokun e ulet
        tabbedPane.addTab("Statistika", scrollStats);        // Tab per statistikat

        // ─────────────────────────────────────────────────────────────────────
        // Shtimi i komponenteve kryesore ne panelin baze
        // ─────────────────────────────────────────────────────────────────────
        add(panelHeader, BorderLayout.NORTH);   // Header ne krye
        add(tabbedPane, BorderLayout.CENTER);   // Tabs ne qender (ze gjithe hapesiren)
    }

    /*
     * METODA: krijoTabeleStilizuar()
     * Krijon nje tabele me stil te personalizuar duke perdorur ngjyrat roze
     * dhe parametra vizuale te pershtatur per lexueshmeri dhe estetike.
     * 
     * @param modeli - DefaultTableModel qe permban te dhenat e tabeles
     * @return JTable - Tabela e stilizuar gati per shfaqje
     */
    private JTable krijoTabeleStilizuar(DefaultTableModel modeli) {
        JTable tabela = new JTable(modeli);  // Krijimi i tabeles bazuar ne model
        
        // Konfigurimi i fontit dhe madhesise se rreshtave per lexueshmeri
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setRowHeight(35);  // Lartesi 35px 
        
        // Stilizimi i header-it te tabeles (rreshti i pare me titujt e kolonave)
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(ROZE_HEADER);  // Sfond roze i erret
        tabela.getTableHeader().setForeground(new Color(139, 0, 139));  // Tekst vjollce per kontrast
        
        // Konfigurimi i ngjyrave te zgjedhjes dhe grid lines
        tabela.setSelectionBackground(new Color(255, 182, 193, 100));  // Roze transparent kur zgjidhet rreshti
        tabela.setGridColor(ROZE_MEDIUM);  // Vija roze midis qelizave
        
        return tabela;  // Kthimi i tabeles se stilizuar
    }

    /*
     * METODA: krijoButonStilizuar()
     * Krijon nje buton me ngjyre dhe efekte hover te personalizuara per
     * te krijuar nje eksperience me interaktive per perdoruesin.
     * 
     * @param teksti - Teksti qe shfaqet ne buton
     * @param ngjyra - Ngjyra baze e butonit
     * @return JButton - Butoni i stilizuar me event listeners
     */
    private JButton krijoButonStilizuar(String teksti, Color ngjyra) {
        JButton btn = new JButton(teksti);
        
        // Konfigurimi i pamjes se butonit
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);  // Tekst i bardhe per kontrast me sfondin
        btn.setBackground(ngjyra);       // Ngjyra e zgjedhur si sfond
        btn.setFocusPainted(false);      // Heq outline-in kur butoni merr focus
        btn.setBorderPainted(false);     // Heq border default te butonit
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));  // Cursor si dore kur kalon mbi buton
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));  // Padding i brendshem

        // ─────────────────────────────────────────────────────────────────────
        // Shtimi i efektit hover: butoni erresohet kur mouse kalon mbi te
        // ─────────────────────────────────────────────────────────────────────
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(ngjyra.darker());  // Erreson ngjyren kur hyn mouse
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(ngjyra);  // Kthen ngjyren origjinale kur del mouse
            }
        });

        return btn;
    }

    /*
     * METODA PUBLIKE: shfaqSkadencat()
     * Popullojne tabelen e skadencave me te dhena nga modeli. Merr dy lista:
     * nje per barne te skaduara dhe nje per barne qe afrohen skadimit.
     * 
     * @param barnatESkaduar - Lista e barnave qe kane skaduar tashme
     * @param afrohenSkadimit - Lista e barnave qe skadon brenda 3 muajve
     */
    public void shfaqSkadencat(List<Barna> barnatESkaduar, List<Barna> afrohenSkadimit) {
        modeliSkadenca.setRowCount(0);  // Pastron tabelen para se te shtoje te dhena te reja
        
        // Formatter per te shfaqur daten ne format dd/MM/yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // ─────────────────────────────────────────────────────────────────────
        // Loop 1: Shton barnet e skaduara ne tabele me status "Skaduar"
        // ─────────────────────────────────────────────────────────────────────
        for (Barna b : barnatESkaduar) {
            modeliSkadenca.addRow(new Object[]{
                    b.getEmri(),                              // Emri i barnes
                    b.getKategoria(),                         // Kategoria (p.sh. Analgjetik)
                    b.getDataSkadimit().format(formatter),    // Data e formatuar
                    b.getFurnizuesi(),                        // Furnizuesi
                    b.getSasia(),                             // Sasia aktuale
                    "Skaduar"                                 // Statusi: Skaduar
            });
        }

        // ─────────────────────────────────────────────────────────────────────
        // Loop 2: Shton barnet qe afrohen skadimit me status "Skadon se shpejti"
        // ─────────────────────────────────────────────────────────────────────
        for (Barna b : afrohenSkadimit) {
            modeliSkadenca.addRow(new Object[]{
                    b.getEmri(),
                    b.getKategoria(),
                    b.getDataSkadimit().format(formatter),
                    b.getFurnizuesi(),
                    b.getSasia(),
                    "Skadon se shpejti"                       // Statusi: Paralajmerim
            });
        }
    }

    /*
     * METODA PUBLIKE: shfaqStokuUlet()
     * Popullojne tabelen e stokut te ulet me barne qe kane sasi nen kufirin
     * minimal (20 njesi). Kjo ndihmon ne identifikimin e barnave qe duhen
     * porositur urgjentisht.
     * 
     * @param barnat - Lista e barnave me stok te ulet
     */
    public void shfaqStokuUlet(List<Barna> barnat) {
        modeliStoku.setRowCount(0);  // Pastron tabelen

        // ─────────────────────────────────────────────────────────────────────
        // Loop: Shton cdo barne ne tabele me informacionin perkates
        // ─────────────────────────────────────────────────────────────────────
        for (Barna b : barnat) {
            modeliStoku.addRow(new Object[]{
                    b.getEmri(),          // Emri i barnes
                    b.getKategoria(),     // Kategoria
                    b.getSasia(),         // Sasia aktuale (e ulet)
                    b.getFurnizuesi(),    // Furnizuesi
                    "Sasi e Ulet"         // Statusi: Sasi e ulet
            });
        }
    }

    /*
     * METODA PUBLIKE: shfaqStatistika()
     * Gjeneron nje raport tekstual te detajuar qe perfshine permbledhje te
     * inventarit, shperndarje sipas kategorive dhe furnizuesve, dhe numra
     * statistikore te ndryshem.
     * 
     * @param sipasKategorise - Map qe mban numrin e barnave per cdo kategori
     * @param sipasFurnizuesit - Map qe mban numrin e barnave per cdo furnizues
     * @param totalBarna - Numri total i barnave ne inventar
     * @param skaduar - Numri i barnave te skaduara
     * @param afrohenSkadimit - Numri i barnave qe afrohen skadimit
     * @param stokuUlet - Numri i barnave me stok te ulet
     */
    public void shfaqStatistika(Map<String, Integer> sipasKategorise,
                                Map<String, Integer> sipasFurnizuesit,
                                int totalBarna, int skaduar, int afrohenSkadimit,
                                int stokuUlet) {
        StringBuilder sb = new StringBuilder();  // StringBuilder per te ndertuar tekstin
        
        // ─────────────────────────────────────────────────────────────────────
        // HEADER: Titulli kryesor i raportit me korniza dekorative
        // ─────────────────────────────────────────────────────────────────────
        sb.append("═══════════════════════════════════════════════════════════\n");
        sb.append("              RAPORT I PERGJITHSHEM I INVENTARIT           \n");
        sb.append("═══════════════════════════════════════════════════════════\n\n");

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 1: Permbledhja e pergjithshme me numra kyc
        // ─────────────────────────────────────────────────────────────────────
        sb.append(" PËRMBLEDHJE E PËRGJITHSHME:\n");
        sb.append("───────────────────────────────────────────────────────────\n");
        sb.append(String.format("  • Totali i Barnave: %d\n", totalBarna));
        sb.append(String.format("  • Barne të Skaduara: %d\n", skaduar));
        sb.append(String.format("  • Afrohen Skadimit: %d\n", afrohenSkadimit));
        sb.append(String.format("  • Me Stok të Ulet: %d\n\n", stokuUlet));

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 2: Shperndarja e barnave sipas kategorive
        // Shfaq sa barne ka ne cdo kategori (Analgjetik, Antibiotik etj.)
        // ─────────────────────────────────────────────────────────────────────
        sb.append(" SHPËRNDARJA SIPAS KATEGORISË:\n");
        sb.append("───────────────────────────────────────────────────────────\n");
        for (Map.Entry<String, Integer> entry : sipasKategorise.entrySet()) {
            sb.append(String.format("  • %-20s: %d barne\n",
                    entry.getKey(),      // Emri i kategorise (p.sh. "Analgjetik")
                    entry.getValue()));  // Numri i barnave ne ate kategori
        }

        // ─────────────────────────────────────────────────────────────────────
        // SEKSIONI 3: Shperndarja e barnave sipas furnizuesve
        // Tregon se sa barne vijne nga cdo furnizues
        // ─────────────────────────────────────────────────────────────────────
        sb.append("\n SHPERNDARJA SIPAS FURNIZUESIT:\n");
        sb.append("───────────────────────────────────────────────────────────\n");
        for (Map.Entry<String, Integer> entry : sipasFurnizuesit.entrySet()) {
            sb.append(String.format("  • %-20s: %d barne\n",
                    entry.getKey(),      // Emri i furnizuesit
                    entry.getValue()));  // Numri i barnave nga ai furnizues
        }

        // ─────────────────────────────────────────────────────────────────────
        // FOOTER: Vija mbyllese e raportit
        // ─────────────────────────────────────────────────────────────────────
        sb.append("\n═══════════════════════════════════════════════════════════\n");

        // Vendos tekstin e ndertuar ne JTextArea per shfaqje
        txtStatistika.setText(sb.toString());
    }

    /*
     * GETTER: getBtnGjenero()
     * Kthen referencen e butonit "Rifresko Raportet" per t'u perdorur
     * nga MainController per te shtuar event listeners.
     * 
     * @return JButton - Referenca e butonit
     */
    public JButton getBtnGjenero() { 
        return btnGjenero; 
    }
}

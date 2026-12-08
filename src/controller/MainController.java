package controller;

import model.Barna;
import model.BarnaManager;
import view.MainFrame;
import view.InventariPanel;
import view.ShtoBarnaPanel;
import view.RaportePanel;
import view.FurnizuesitPanel;

import javax.swing.JOptionPane;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Color;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

// Klasa MainController eshte pergjegjese per te menaxhuar te gjitha veprimet e programit
// Ajo lidh View (nderfaqen grafike) me Model (te dhenat)
public class MainController {
    private MainFrame frame;
    private BarnaManager menaxheri;
    private InventariPanel panelInventari;
    private ShtoBarnaPanel panelShto;
    private RaportePanel panelRaporte;
    private FurnizuesitPanel panelFurnizuesit;

    // Konstruktori qe inicializon te gjitha komponentet e sistemit
    public MainController() {
        menaxheri = new BarnaManager();
        frame = new MainFrame();

        inicializoPanelet();
        inicializoListeners();

        // Shfaq panelin e inventarit si panel te pare kur hapet programi
        frame.getCardLayout().show(frame.getPanelKryesor(), "inventari");
        panelInventari.shfaqBarnat(menaxheri.merrBarnen());
    }

    // Metoda qe krijon te gjitha panelet e sistemit dhe i shton ne MainFrame
    // Perdor CardLayout per te ndryshuar midis paneleve te ndryshme
    private void inicializoPanelet() {
        // Krijon instance te te gjitha paneleve
        panelInventari = new InventariPanel();
        panelShto = new ShtoBarnaPanel();
        panelRaporte = new RaportePanel();
        panelFurnizuesit = new FurnizuesitPanel();

        // I shton panelet ne panelin kryesor me emra unike (identifikues)
        // Keto emra do te perdoren per te ndryshuar panelet me CardLayout
        frame.getPanelKryesor().add(panelInventari, "inventari");
        frame.getPanelKryesor().add(panelShto, "shto");
        frame.getPanelKryesor().add(panelRaporte, "raporte");
        frame.getPanelKryesor().add(panelFurnizuesit, "furnizuesit");

        // Mbush ComboBox-in e furnizuesve me te dhenat ekzistuese
        for (String f : menaxheri.merrFurnizuesit()) {
            panelShto.getCmbFurnizuesi().addItem(f);
        }
    }

    // Metoda qe i shton pergjues te gjitha butonave te sistemit
    // Kur perdoruesi klikon nje buton, thirret metoda perkatese
    private void inicializoListeners() {
        // Listener per butonin Inventari,shfaq panelin e inventarit
        frame.getBtnInventari().addActionListener(e -> {
            frame.getCardLayout().show(frame.getPanelKryesor(), "inventari");
            panelInventari.shfaqBarnat(menaxheri.merrBarnen());
        });

        // Listener per butonin Shto Barne, qe shfaq panelin per te shtuar barne te re
        frame.getBtnShtoBarnen().addActionListener(e -> {
            frame.getCardLayout().show(frame.getPanelKryesor(), "shto");
            panelShto.pastroFormen();
        });

        // Listener per butonin Raporte, qe shfaq panelin e raporteve dhe gjeneron raporte te reja
        frame.getBtnRaporte().addActionListener(e -> {
            frame.getCardLayout().show(frame.getPanelKryesor(), "raporte");
            gjenerojRaporte();
        });

        // Listener per butonin Furnizuesit, qe shfaq panelin e furnizuesve me statistika
        frame.getBtnFurnizuesit().addActionListener(e -> {
            frame.getCardLayout().show(frame.getPanelKryesor(), "furnizuesit");
            panelFurnizuesit.shfaqFurnizuesit(menaxheri.merrFurnizuesit(),
                    menaxheri.merrStatistikatSipasFurnizuesit());
        });

        // Listeners per panelin e inventarit
        panelInventari.getBtnKerko().addActionListener(e -> kerkoBarnat());
        panelInventari.getBtnRifre().addActionListener(e -> {
            panelInventari.getTxtKerko().setText("");
            panelInventari.shfaqBarnat(menaxheri.merrBarnen());
        });
        panelInventari.getBtnFshij().addActionListener(e -> fshijBarna());
        panelInventari.getBtnEdit().addActionListener(e -> modifikoBarna());

        // Listeners per panelin e shtimit te barnes
        panelShto.getBtnRuaj().addActionListener(e -> shtoBarna());
        panelShto.getBtnPastro().addActionListener(e -> panelShto.pastroFormen());

        // Listener per butonin e gjenerimit te raporteve
        panelRaporte.getBtnGjenero().addActionListener(e -> gjenerojRaporte());

        // Listener per shtimin e furnizuesit te ri
        panelFurnizuesit.getBtnShto().addActionListener(e -> shtoFurnizues());

        panelFurnizuesit.getBtnFshij().addActionListener(e -> fshijFurnizues());
    }

    // Metoda per kerkimin e barnave sipas termit te kerkuar
    // Merr tekstin nga fusha e kerkimit dhe i filtron barnat
    private void kerkoBarnat() {
        String termi = panelInventari.getTxtKerko().getText().trim();
        if (termi.isEmpty()) {
            // Nese fusha e kerkimit eshte bosh, shfaq te gjitha barnat
            panelInventari.shfaqBarnat(menaxheri.merrBarnen());
        } else {
            // Nese ka tekst, kerkon barnat qe perputhen me termin
            panelInventari.shfaqBarnat(menaxheri.kerko(termi));
        }
    }

    // Metoda per te shtuar barne te re ne sistem
// Merr te dhenat nga forma, i validon ato, dhe e shton barnen nese te gjitha jane te sakta
    private void shtoBarna() {
        // Ruajme listë gabimesh qe do t'i shfaqim te perdoruesi
        StringBuilder gabimet = new StringBuilder();

        // VALIDIMI 1: EMRI I BARNES
        // Hapi 1: Merr emrin dhe largo hapesirat e teperta
        String emri = panelShto.getTxtEmri().getText().trim();

        try {
            // Hapi 2: Kontrollon nese fusha eshte bosh
            if (emri.isEmpty()) {
                throw new Exception("Ju lutem shkruani emrin e barnes!");
            }

            // Hapi 3: Kontrollon gjatesine minimale (duhet te jete te pakten 3 karaktere)
            if (emri.length() < 3) {
                throw new Exception("Emri duhet te permbaje te pakten 3 karaktere.");
            }

            // Hapi 4: Kontrollon nese emri permban vetem numra
            if (emri.matches("\\d+")) {
                throw new Exception("Emri nuk mund te permbaje vetem numra.");
            }

            // Hapi 5: Kontrollon nese emri permban karaktere speciale
            if (!emri.matches("^[a-zA-Z0-9 ]+$")) {
                throw new Exception("Emri nuk mund te permbaje karaktere speciale.");
            }
        } catch (Exception ex) {
            gabimet.append("- ").append(ex.getMessage()).append("\n");
        }

        // VALIDIMI 2: SASIA
        // Hapi 1: Merr vleren e sasise si tekst dhe largo hapesirat
        String sasiaStr = panelShto.getTxtSasia().getText().trim();
        int sasia = -1;

        try {
            // Hapi 2: Kontrollon nese fusha eshte bosh
            if (sasiaStr.isEmpty()) {
                throw new Exception("Ju lutem shkruani sasine!");
            }

            // Hapi 3: Konverton tekstin ne numer te plote (integer)
            sasia = Integer.parseInt(sasiaStr);

            // Hapi 4: Kontrollon nese numri eshte negativ
            if (sasia < 0) {
                throw new Exception("Sasia nuk mund te jete negative.");
            }
        } catch (NumberFormatException nf) {
            gabimet.append("- Sasia duhet te jete numer.\n");
        } catch (Exception ex) {
            gabimet.append("- ").append(ex.getMessage()).append("\n");
        }

        // VALIDIMI 3: CMIMI
        // Hapi 1: Merr cmimin si tekst dhe largo hapesirat
        String cmimiStr = panelShto.getTxtCmimi().getText().trim();
        double cmimi = -1;

        try {
            // Hapi 2: Kontrollon nese fusha eshte bosh
            if (cmimiStr.isEmpty()) {
                throw new Exception("Ju lutem shkruani cmimin!");
            }

            // Hapi 3: Konverton tekstin ne numer decimal (double)
            cmimi = Double.parseDouble(cmimiStr);

            // Hapi 4: Kontrollon nese cmimi eshte me i madh se zero
            if (cmimi <= 0) {
                throw new Exception("Cmimi duhet te jete pozitiv.");
            }

            // Hapi 5: Kontrollon 1-2 shifra pas presjes dhjetore
            if (!cmimiStr.matches("\\d+(\\.\\d{1,2})?")) {
                throw new Exception("Cmimi duhet te jete numer i vlefshem (deri ne 2 shifra pas presjes).");
            }
        } catch (NumberFormatException nf) {
            gabimet.append("- Cmimi duhet te jete numer.\n");
        } catch (Exception ex) {
            gabimet.append("- ").append(ex.getMessage()).append("\n");
        }

        // VALIDIMI 4: KATEGORIA
        String kategoria = (String) panelShto.getCmbKategoria().getSelectedItem();

        // VALIDIMI 5: DATA E SKADIMIT
        Date data = (Date) panelShto.getSpnData().getValue();
        LocalDate dataSkadimit = data.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        boolean dataNeTeShkuaren = false;
        if (dataSkadimit.isBefore(LocalDate.now())) {
            dataNeTeShkuaren = true;
        }

        // VALIDIMI 6: FURNIZUESI
        String furnizues = (String) panelShto.getCmbFurnizuesi().getSelectedItem();
        try {
            if (furnizues == null || furnizues.trim().isEmpty()) {
                throw new Exception("Ju lutem zgjidhni nje furnizues.");
            }
            furnizues = furnizues.trim();
            if (furnizues.matches("\\d+")) {
                throw new Exception("Emri i furnizuesit nuk mund te permbaje vetem numra.");
            }
        } catch (Exception ex) {
            gabimet.append("- ").append(ex.getMessage()).append("\n");
        }

        // Nese ka gabime, i shfaqim te gjitha dhe ndalojme shtimin
        if (gabimet.length() > 0) {
            shfaqGabim(gabimet.toString());
            return;
        }

        // Nese data e skadimit eshte ne te shkuaren, pyet perdoruesin
        if (dataNeTeShkuaren) {
            int konfirmo = JOptionPane.showConfirmDialog(frame,
                    "Data e skadimit e ka kaluar afatin. Deshironi te vazhdoni?",
                    "Paralajmerim",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (konfirmo != JOptionPane.YES_OPTION) return;
        }

        // Merr pershkrimin (eshte opsional, prandaj nuk ka validim)
        String pershkrimi = panelShto.getTxtPershkrimi().getText().trim();

        // SHTIMI I BARNES
        Barna barna = new Barna(emri, kategoria, dataSkadimit,
                furnizues, sasia, cmimi, pershkrimi);

        menaxheri.shtoBarnen(barna);

        if (!menaxheri.merrFurnizuesit().contains(furnizues)) {
            menaxheri.shtoFurnizues(furnizues);
            panelShto.getCmbFurnizuesi().addItem(furnizues);
        }

        shfaqSuksesi("Barna u shtua me sukses!");
        panelShto.pastroFormen();
    }
    // Metoda per te fshire nje barne nga inventari
    // Merr rreshtin e zgjedhur nga tabela dhe e fshin barnen perkatese
    private void fshijBarna() {
        // Merr numrin e rreshtit te zgjedhur nga tabela
        int rreshtiZgjedhur = panelInventari.getTabela().getSelectedRow();

        // Kontrollon nese eshte zgjedhur ndonje rresht
        if (rreshtiZgjedhur == -1) {
            shfaqGabim("Ju lutem zgjidhni nje barne per ta fshire!");
            return;
        }

        // Merr ID-ne e barnes nga kolona e pare e rreshtit te zgjedhur
        String id = (String) panelInventari.getTabela().getValueAt(rreshtiZgjedhur, 0);

        // Shfaq dialog konfirmimi per te siguruar qe perdoruesi deshiron te fshije
        int konfirmo = JOptionPane.showConfirmDialog(frame,
                "Jeni te sigurt qe deshironi ta fshini kete barn?",
                "Konfirmo Fshirjen",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        // Nese perdoruesi konfirmon, fshije barnen
        if (konfirmo == JOptionPane.YES_OPTION) {
            menaxheri.fshijBarnen(id);
            panelInventari.shfaqBarnat(menaxheri.merrBarnen());
            shfaqSuksesi("Barna u fshi me sukses!");
        }
    }

    // Metoda per te modifikuar te dhenat e nje barne ekzistuese
// Hap nje dialog me fusha per te ndryshuar emrin, sasine dhe cmimin
    private void modifikoBarna() {
        // Merr rreshtin e zgjedhur nga tabela
        int rreshtiZgjedhur = panelInventari.getTabela().getSelectedRow();

        // Kontrollon nese eshte zgjedhur ndonje rresht
        if (rreshtiZgjedhur == -1) {
            shfaqGabim("Ju lutem zgjidhni nje barne per ta modifikuar!");
            return;
        }

        // Merr ID-ne e barnes nga tabela
        String id = (String) panelInventari.getTabela().getValueAt(rreshtiZgjedhur, 0);

        // Kerkon barnen ne listen e barnave sipas ID-se
        Barna barnaAktuale = null;
        for (Barna b : menaxheri.merrBarnen()) {
            if (b.getId().equals(id)) {
                barnaAktuale = b;
                break;
            }
        }

        // Nese barna nuk gjendet, ndalon ekzekutimin
        if (barnaAktuale == null) return;

        // KRIJIMI I DIALOGUT PER MODIFIKIM
        // Krijon nje dritare modale (dialog) per te modifikuar barnen
        JDialog dialog = new JDialog(frame, "Modifiko Barnen", true);

        // Perdor GridBagLayout per te vendosur elementet ne dialog
        // GridBagLayout lejon kontroll te plote te pozicionit dhe madhesise se elementeve
        dialog.setLayout(new GridBagLayout());
        dialog.setSize(500, 300);
        dialog.setLocationRelativeTo(frame); // E vendos dialogun ne qender te MainFrame

        // GridBagConstraints perdoret per te specifikuar si duhet te vendosen komponentet
        // Ne GridBagLayout, cdo komponent ka nje set constraints (kufizime)
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; // Komponentet zevendosen horizontalisht
        gbc.insets = new Insets(8, 10, 8, 10); // Hapesira rreth komponenteve (lart, majtas, poshte, djathtas)

        // Krijon fushat e tekstit me vlerat aktuale te barnes
        JTextField txtEmri = new JTextField(barnaAktuale.getEmri(), 20);
        JTextField txtSasia = new JTextField(String.valueOf(barnaAktuale.getSasia()), 20);
        JTextField txtCmimi = new JTextField(String.valueOf(barnaAktuale.getCmimi()), 20);

        // Shton etiketat dhe fushat e tekstit ne dialog duke perdorur GridBagLayout

        // Rreshti 1: Emri
        gbc.gridx = 0; // Kolona 0 (etiketa)
        gbc.gridy = 0; // Rreshti 0
        dialog.add(new JLabel("Emri:"), gbc);
        gbc.gridx = 1; // Kolona 1 (fusha e tekstit)
        dialog.add(txtEmri, gbc);

        // Rreshti 2: Sasia
        gbc.gridx = 0;
        gbc.gridy = 1;
        dialog.add(new JLabel("Sasia:"), gbc);
        gbc.gridx = 1;
        dialog.add(txtSasia, gbc);

        // Rreshti 3: Cmimi
        gbc.gridx = 0;
        gbc.gridy = 2;
        dialog.add(new JLabel("Cmimi:"), gbc);
        gbc.gridx = 1;
        dialog.add(txtCmimi, gbc);

        // Krijon butonin "Ruaj"
        JButton btnRuaj = new JButton("Ruaj");
        btnRuaj.setBackground(new Color(255, 192, 203));
        btnRuaj.setForeground(Color.WHITE);
        btnRuaj.setOpaque(true);
        btnRuaj.setBorderPainted(false);

        // Ruaj referencen finale te barnes per ta perdorur ne listener
        Barna barnaFinal = barnaAktuale;

        // Event listener per butonin Ruaj
        btnRuaj.addActionListener(e -> {
            // Ruajme listë gabimesh qe do t'i shfaqim te perdoruesi
            StringBuilder gabimet = new StringBuilder();

            // VALIDIMI 1: EMRI
            String emri = txtEmri.getText().trim();
            try {
                if (emri.isEmpty()) throw new Exception("Ju lutem shkruani emrin e barnes!");
                if (emri.length() < 3) throw new Exception("Emri duhet te permbaj te pakten 3 karaktere.");
                if (emri.matches("\\d+")) throw new Exception("Emri nuk mund te permbaje vetem numra.");
                if (!emri.matches("^[a-zA-Z0-9 ]+$")) throw new Exception("Emri nuk mund te permbaje karaktere speciale.");
            } catch (Exception ex) {
                gabimet.append("- ").append(ex.getMessage()).append("\n");
            }

            // VALIDIMI 2: SASIA
            int sasia = -1;
            try {
                String sasiaStr = txtSasia.getText().trim();
                if (sasiaStr.isEmpty()) throw new Exception("Ju lutem shkruani sasine!");
                sasia = Integer.parseInt(sasiaStr);
                if (sasia < 0) throw new Exception("Sasia nuk mund te jete negative.");
            } catch (NumberFormatException nf) {
                gabimet.append("- Sasia duhet te jete numer.\n");
            } catch (Exception ex) {
                gabimet.append("- ").append(ex.getMessage()).append("\n");
            }

            // VALIDIMI 3: CMIMI
            double cmimi = -1;
            try {
                String cmimiStr = txtCmimi.getText().trim();
                if (cmimiStr.isEmpty()) throw new Exception("Ju lutem shkruani cmimin!");
                cmimi = Double.parseDouble(cmimiStr);
                if (cmimi <= 0) throw new Exception("Cmimi duhet te jete pozitiv.");
                if (!cmimiStr.matches("\\d+(\\.\\d{1,2})?")) throw new Exception("Cmimi duhet te jete numer i vlefshem (deri 2 shifra pas presjes).");
            } catch (NumberFormatException nf) {
                gabimet.append("- Cmimi duhet te jete numer.\n");
            } catch (Exception ex) {
                gabimet.append("- ").append(ex.getMessage()).append("\n");
            }

            // Nese ka gabime, i shfaqim te gjitha
            if (gabimet.length() > 0) {
                shfaqGabim(gabimet.toString());
                return;
            }

            // Perditesohen te dhenat e barnes
            barnaFinal.setEmri(emri);
            barnaFinal.setSasia(sasia);
            barnaFinal.setCmimi(cmimi);

            // Rifresko tabelen per te shfaqur ndryshimet
            panelInventari.shfaqBarnat(menaxheri.merrBarnen());

            // Mbyll dialogun dhe shfaq mesazh suksesi
            dialog.dispose();
            shfaqSuksesi("Barna u perditesua me sukses!");
        });

        // Shton butonin Ruaj ne fund te dialogut
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; // Butoni zgjerohet ne 2 kolona
        gbc.anchor = GridBagConstraints.CENTER; // E vendos ne qender
        dialog.add(btnRuaj, gbc);

        // Shfaq dialogun
        dialog.setVisible(true);
    }
    // Metoda per te gjeneruar raporte te plota te sistemit
    // Thirr te gjitha metodat e raportimit dhe i shfaq rezultatet ne panelin e raporteve
    private void gjenerojRaporte() {
        // Shfaq raport per barnat e skaduara dhe ato qe afrohen skadimit
        panelRaporte.shfaqSkadencat(
                menaxheri.merrBarnateSkaduara(),
                menaxheri.merrBarnatQeAfrohenSkadimit()
        );

        // Shfaq raport per barnat me stok te ulet
        panelRaporte.shfaqStokuUlet(menaxheri.merrBarnatMeStokTeUlet());

        // Shfaq statistikat e pergjithshme
        panelRaporte.shfaqStatistika(
                menaxheri.merrStatistikatSipasKategorise(),
                menaxheri.merrStatistikatSipasFurnizuesit(),
                menaxheri.merrBarnen().size(),
                menaxheri.merrBarnateSkaduara().size(),
                menaxheri.merrBarnatQeAfrohenSkadimit().size(),
                menaxheri.merrBarnatMeStokTeUlet().size()
        );
    }

    // Metoda per te shtuar furnizues te ri ne sistem
    // Merr emrin e furnizuesit nga fusha e tekstit dhe e shton ne liste
    private void shtoFurnizues() {
        String furnizues = panelFurnizuesit.getTxtFurnizues().getText().trim();

        // Kontrollon nese fusha eshte bosh
        if (furnizues.isEmpty()) {
            shfaqGabim("Ju lutem shkruani emrin e furnizuesit!");
            return;
        }

        // Kontrollon gjatesine minimale te emrit te furnizuesit
        if (furnizues.length() < 2) {
            shfaqGabim("Emri i furnizuesit duhet te kete te pakten 2 karaktere!");
            return;
        }

        // Kontrollon nese furnizuesi permban vetem numra
        if (furnizues.matches("\\d+")) {
            shfaqGabim("Emri i furnizuesit nuk mund te permbaje vetem numra!");
            return;
        }

        // Kontrollon nese furnizuesi permban karaktere speciale
        // Lejohen vetem shkronja, numra dhe hapesira
        if (!furnizues.matches("^[a-zA-Z0-9 ]+$")) {
            shfaqGabim("Emri i furnizuesit nuk mund te permbaje karaktere speciale!");
            return;
        }

        // Kontrollon nese furnizuesi ekziston tashme ne liste
        if (menaxheri.merrFurnizuesit().contains(furnizues)) {
            shfaqGabim("Ky furnizues ekziston tashme!");
            return;
        }

        // E shton furnizuesin ne menaxher dhe ne ComboBox te paneles se shtimit
        menaxheri.shtoFurnizues(furnizues);
        panelShto.getCmbFurnizuesi().addItem(furnizues);

        // Rifresko listen e furnizuesve dhe pastro formen
        panelFurnizuesit.shfaqFurnizuesit(menaxheri.merrFurnizuesit(),
                menaxheri.merrStatistikatSipasFurnizuesit());
        panelFurnizuesit.getTxtFurnizues().setText("");
        shfaqSuksesi("Furnizuesi u shtua me sukses!");
    }// Metoda per te fshire furnizues nga sistemi
    // Merr furnizuesin e zgjedhur nga tabela dhe e fshin nese eshte e mundur


    private void fshijFurnizues() {

        // Merr rreshtin e zgjedhur nga tabela e furnizuesve
        int rreshtiZgjedhur = panelFurnizuesit.getTabela().getSelectedRow();

        // Kontrollon nese nuk eshte zgjedhur asnje furnizues
        if (rreshtiZgjedhur == -1) {
            shfaqGabim("Ju lutem zgjidhni nje furnizues nga lista!");
            return;
        }

        // Merr emrin e furnizuesit nga tabela
        String furnizues = panelFurnizuesit.getTabela()
                .getValueAt(rreshtiZgjedhur, 0).toString();

        // Pyet perdoruesin per konfirmim para fshirjes
        int konfirmim = JOptionPane.showConfirmDialog(frame,
                "Jeni i sigurt qe doni ta fshini furnizuesin?",
                "Konfirmim",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        // Nese perdoruesi nuk konfirmon, ndalon veprimin
        if (konfirmim != JOptionPane.YES_OPTION) {
            return;
        }

        // Tenton te fshije furnizuesin nga menaxheri
        boolean uFshi = menaxheri.fshijFurnizues(furnizues);

        // Kontrollon nese furnizuesi nuk mund te fshihet
        if (!uFshi) {
            shfaqGabim("Furnizuesi nuk mund te fshihet sepse ka barna te lidhura!");
            return;
        }

        // Rifreskon listen e furnizuesve dhe ComboBox
        panelFurnizuesit.shfaqFurnizuesit(
                menaxheri.merrFurnizuesit(),
                menaxheri.merrStatistikatSipasFurnizuesit()
        );

        panelShto.getCmbFurnizuesi().removeItem(furnizues);

        // Shfaq mesazh suksesi
        shfaqSuksesi("Furnizuesi u fshi me sukses!");
    }
    // Metoda per te shfaqur mesazh gabimi ne nje dritare pop-up
    // Perdor JOptionPane per te krijuar dialog me ikone ERROR
    private void shfaqGabim(String mesazhi) {
        JOptionPane.showMessageDialog(frame, mesazhi, "Gabim",
                JOptionPane.ERROR_MESSAGE);
    }

    // Metoda per te shfaqur mesazh suksesi ne nje dritare pop-up
    // Perdor JOptionPane per te krijuar dialog me ikone INFORMATION
    private void shfaqSuksesi(String mesazhi) {
        JOptionPane.showMessageDialog(frame, mesazhi, "Sukses",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

package model;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

// Klasa BarnaManager menaxhon te gjitha barnat dhe furnizuesit ne sistem
// Ajo eshte pergjegjeese per shtimin, fshirjen, kerkimin dhe raportimin e barnave
public class BarnaManager {
    // Lista qe ruan te gjitha barnat ne sistem
    private List<Barna> barnat;

    // Lista qe ruan te gjithe furnizuesit e regjistruar
    private List<String> furnizuesit;

    // Konstruktori qe inicializon listen e barnave dhe furnizuesve, i cili thirret automatikisht kur krijohet nje objekt i ri BarnaManager
    public BarnaManager() {
        // Krijon nje ArrayList bosh per barnat
        this.barnat = new ArrayList<>();

        // Krijon nje ArrayList bosh per furnizuesit
        this.furnizuesit = new ArrayList<>();

        // Therret metoden qe shton te dhena shembull ne sistem
        shtoTeDhenaShembull();
    }

    // Metoda qe shton te dhena fillestare (shembull) ne sistem
    // Perdoret per te pasur disa barna dhe furnizues kur programi fillon
    private void shtoTeDhenaShembull() {

        furnizuesit.add("RejsiFarma");
        furnizuesit.add("IMI Pharma Albania");
        furnizuesit.add("Avicena");
        furnizuesit.add("Aulona Pharm sh.a.");

        barnat.add(new Barna("Paracetamol 500mg", "Analgjetik",
                LocalDate.now().plusMonths(2), "RejsiFarma", 15, 2.50, "Per dhimbje dhe ethe"));


        barnat.add(new Barna("Ibuprofen 400mg", "Antiinflamator",
                LocalDate.now().plusMonths(8), "IMI Pharma Albania", 50, 3.20, "Antiinflamator josteroid"));


        barnat.add(new Barna("Amoxicilin 500mg", "Antibiotik",
                LocalDate.now().plusMonths(1), "Avicena", 8, 5.80, "Antibiotik me spekter te gjere"));


        barnat.add(new Barna("Omeprazol 20mg", "Gastroprotektiv",
                LocalDate.now().plusYears(1), "Aulona Pharm sh.a.", 35, 4.50, "Per probleme gastrointestinale"));


        barnat.add(new Barna("Vitamina C 1000mg", "Vitamin",
                LocalDate.now().minusMonths(1), "RejsiFarma", 60, 1.80, "Suplement vitaminash"));


        barnat.add(new Barna("Aspirin 100mg", "Antikoagulant",
                LocalDate.now().plusMonths(6), "IMI Pharma Albania", 12, 2.00, "Per antikoagulim"));
    }

    // Metoda per te shtuar nje barne te re ne listen e barnave
    // Parametri: objekt i tipit Barna qe do te shtohet ne liste
    public void shtoBarnen(Barna barna) {
        // Shton barnen e re ne fund te listes
        barnat.add(barna);
    }

    // Metoda per te fshire nje barne nga lista sipas ID-se
    // Parametri: ID e barnes qe do te fshihet
    public void fshijBarnen(String id) {
        // Perdor removeIf per te hequr barnen qe ka ID perkatese
        barnat.removeIf(b -> b.getId().equals(id));
    }

    // Metoda per te perditesuar te dhenat e nje barne ekzistuese
    // Parametrat: ID e barnes dhe objekti i ri Barna me te dhena te reja
    public void perditesoBarnen(String id, Barna barnaRe) {

        for (int i = 0; i < barnat.size(); i++) {
            // Kontrollon nese barna ne pozicionin i ka ID qe po kerkojme
            if (barnat.get(i).getId().equals(id)) {
                // Zevendes barnen e vjeter me barnen e re ne pozicionin i
                barnat.set(i, barnaRe);
                // Nderpret ciklin pasi e gjeti dhe e zevendoi barnen
                break;
            }
        }
    }

    // Metoda per te marre listen e te gjitha barnave
    // Kthen nje kopje te listes
    public List<Barna> merrBarnen() {
        // Krijon dhe kthen nje ArrayList te re me te njejtat elemente
        return new ArrayList<>(barnat);
    }

    // Metoda per te marre vetem barnat qe jane skaduar
    // Kthen nje liste te re me barnat e skaduara
    public List<Barna> merrBarnateSkaduara() {
        // Perdor stream API per te filtruar barnat
        return barnat.stream()
                // Mban vetem barnat per te cilat metoda eshteSkaduar() kthen true
                .filter(Barna::eshteSkaduar)
                // Konverton stream-in ne liste dhe e kthen
                .collect(Collectors.toList());
    }

    // Metoda per te marre barnat qe afrohen skadimit (brenda 3 muajve)
    // Kthen listen e renditur sipas dates se skadimit
    public List<Barna> merrBarnatQeAfrohenSkadimit() {
        return barnat.stream()
                // Mban vetem barnat per te cilat metoda afrohetSkadimi() kthen true
                .filter(Barna::afrohetSkadimi)
                // I rendit barnat sipas dates se skadimit (ajo me skadencen me te afert me para)
                .sorted(Comparator.comparing(Barna::getDataSkadimit))
                // Konverton stream-in ne liste dhe e kthen
                .collect(Collectors.toList());
    }

    // Metoda per te marre barnat me stok te ulet (sasia < 20)
    // Kthen listen e renditur sipas sasise
    public List<Barna> merrBarnatMeStokTeUlet() {
        return barnat.stream()
                // Mban vetem barnat per te cilat metoda stokUlet() kthen true
                .filter(Barna::stokUlet)
                // I rendit sipas sasise ne rendin rrites nga me e vogla tek me e madhja
                .sorted(Comparator.comparingInt(Barna::getSasia))
                // Konverton stream-in ne liste dhe e kthen
                .collect(Collectors.toList());
    }

    // Metoda per te marre statistika se sa barna ka nga cdo kategori
    // Kthen nje HashMap ku celesi eshte kategoria dhe vlera eshte numri i barnave
    public Map<String, Integer> merrStatistikatSipasKategorise() {
        // Krijon nje HashMap bosh per te ruajtur statistikat
        Map<String, Integer> stats = new HashMap<>();


        for (Barna b : barnat) {
            // Per cdo barne, merr kategorine dhe shton 1 ne numrin e saj
            // getOrDefault merr vleren ekzistuese ose kthen 0 nese nuk ekziston
            stats.put(b.getKategoria(), stats.getOrDefault(b.getKategoria(), 0) + 1);
        }

        // Kthen HashMap-in me statistikat
        return stats;
    }

    // Metoda per te marre statistika se sa barna ka nga cdo furnizues
    // Kthen nje HashMap ku celesi eshte furnizuesi dhe vlera eshte numri i barnave
    public Map<String, Integer> merrStatistikatSipasFurnizuesit() {
        // Krijon nje HashMap bosh per te ruajtur statistikat
        Map<String, Integer> stats = new HashMap<>();

        // Iteroj neper te gjitha barnat
        for (Barna b : barnat) {
            // Per cdo barne, merr furnizuesin dhe shton 1 ne numrin e tij
            // getOrDefault merr vleren ekzistuese ose kthen 0 nese nuk ekziston
            stats.put(b.getFurnizuesi(), stats.getOrDefault(b.getFurnizuesi(), 0) + 1);
        }

        // Kthen HashMap-in me statistikat
        return stats;
    }

    // Metoda per te shtuar nje furnizues te ri ne liste
    // Parametri: emri i furnizuesit qe do te shtohet
    public void shtoFurnizues(String furnizues) {
        // Kontrollon nese furnizuesi nuk ekziston tashme ne liste
        if (!furnizuesit.contains(furnizues)) {
            // Nese nuk ekziston, e shton ne liste
            furnizuesit.add(furnizues);
        }
    }

    // Fshin furnizues nga lista nese nuk ka barna te lidhura
    public boolean fshijFurnizues(String furnizues) {
        if (furnizues == null || furnizues.trim().isEmpty()) {
            return false;
        }

        // Kontrollon nese ka barna me kete furnizues
        for (Barna b : barnat) {
            if (b.getFurnizuesi().equals(furnizues)) {
                return false;
            }
        }

        return furnizuesit.remove(furnizues);
    }

    // Metoda per te marre listen e te gjithe furnizuesve
    // Kthen nje kopje te listes
    public List<String> merrFurnizuesit() {
        // Krijon dhe kthen nje ArrayList te re me te njejtet elemente
        return new ArrayList<>(furnizuesit);
    }

    // Metoda per te kerkuar barna sipas nje termi kerkimi
    // Kerkon ne emrin, kategorine dhe furnizuesin e barnes
    // Parametri: termi qe perdoruesi kerkon
    public List<Barna> kerko(String termi) {
        // Konverton termin ne shkronja te vogla per krahasim pa ndjeshmeri
        String termiLower = termi.toLowerCase();

        return barnat.stream()
                // Filtron barnat qe perputhen me termin ne emri, kategori ose furnizues
                .filter(b -> b.getEmri().toLowerCase().contains(termiLower) ||
                        b.getKategoria().toLowerCase().contains(termiLower) ||
                        b.getFurnizuesi().toLowerCase().contains(termiLower))
                // Konverton stream-in ne liste dhe e kthen
                .collect(Collectors.toList());
    }
}

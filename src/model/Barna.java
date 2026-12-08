package model;

import java.time.LocalDate;
import java.util.UUID;

// Klasa Barna perfaqeson nje barne ne sistemin e menaxhimit te farmacise.
// Kjo eshte klase Entity qe ruan te gjitha te dhenat per nje barne.


// Pergjegjesite kryesore te klases jane:
// - Ruajtja e informacionit te barnes (emri, kategoria, cmimi, etj.)
// - Ofrimi i metodave per kontroll (skadim, stok i ulet)
// - Zbatimi i enkapsulimit duke mbajtur atributet private
public class Barna {

    // ATRIBUTET PRIVATE TE KLASES

    // ID unik qe gjenerohet automatikisht per cdo barne
    // Përdoret per identifikim unik ne sistem
    private String id;

    // Emri i plote i barnes ("Paracetamol 500mg")
    private String emri;

    // Kategoria e barnes ("Antibiotik")
    private String kategoria;

    // Data kur barna skadon
    private LocalDate dataSkadimit;

    // Emri i furnizuesit qe e ka sjelle barnen
    private String furnizuesi;

    // Sasia e disponueshme ne magazinë
    private int sasia;

    // Cmimi i barnes
    private double cmimi;

    // Pershkrim shtese per barnen (opsional)
    private String pershkrimi;



    // Konstruktor qe krijon objekt te ri Barna
    // Gjeneron ID unik me UUID
    // Inicializon te gjitha atributet

    // @param emri i barnes
    // @param kategoria e barnes
    // @param data e skadimit
    // @param furnizuesi i barnes
    // @param sasia fillestare
    // @param cmimi i barnes
    // @param pershkrim
    public Barna(String emri, String kategoria, LocalDate dataSkadimit,
                 String furnizuesi, int sasia, double cmimi, String pershkrimi) {

        // Gjeneron ID unik 8-shifror duke perdorur UUID
        this.id = UUID.randomUUID().toString().substring(0, 8);

        // Inicializimi i te gjitha atributeve
        this.emri = emri;
        this.kategoria = kategoria;
        this.dataSkadimit = dataSkadimit;
        this.furnizuesi = furnizuesi;
        this.sasia = sasia;
        this.cmimi = cmimi;
        this.pershkrimi = pershkrimi;
    }



    // Metoda GETTER

    // Kthen Atibutet e barnes.
    // Perdoret vetem per lexim, jo per ndryshim

    //Kthen Id e barnes
    public String getId() {
        return id;
    }

    // Kthen emrin e barnes
    public String getEmri() {
        return emri;
    }

    // Kthen kategorine e barnes
    public String getKategoria() {
        return kategoria;
    }

    // Kthen daten e skadimit
    public LocalDate getDataSkadimit() {
        return dataSkadimit;
    }

    // Kthen furnizuesin e barnes
    public String getFurnizuesi() {
        return furnizuesi;
    }

    // Kthen sasine aktuale ne magazine
    public int getSasia() {
        return sasia;
    }

    // Kthen cmimin e barnes
    public double getCmimi() {
        return cmimi;
    }

    // Kthen pershkrimin e barnes
    public String getPershkrimi() {
        return pershkrimi;
    }





    //Metodat Setter

    // Ndryshon emrin e barnes
    // Gjithashtu behet validimi i vlerave te marra ne controller package
    public void setEmri(String emri) {
        this.emri = emri;
    }

    // Ndryshon kategorine e barnes
    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    // Ndryshon daten e skadimit
    public void setDataSkadimit(LocalDate dataSkadimit) {
        this.dataSkadimit = dataSkadimit;
    }

    // Ndryshon furnizuesin e barnes
    public void setFurnizuesi(String furnizuesi) {
        this.furnizuesi = furnizuesi;
    }

    // Ndryshon sasine ne magazine
    public void setSasia(int sasia) {
        this.sasia = sasia;
    }

    // Ndryshon cmimin e barnes
    public void setCmimi(double cmimi) {
        this.cmimi = cmimi;
    }

    // Ndryshon pershkrimin e barnes
    public void setPershkrimi(String pershkrimi) {
        this.pershkrimi = pershkrimi;
    }


    //Metoda kontrolli per cilesite qe kane barnat


    // Kontrollon nese barna eshte skaduar,duke krahasuar daten e skadimit me daten e sotme
    public boolean eshteSkaduar() {
        return dataSkadimit.isBefore(LocalDate.now());
    }

    // Kontrollon nese barna skadon brenda 3 muajve
    // Data e skadimit eshte pas dates se sotme DHE data e skadimit eshte ne 3 muajt e ardhshem.
    public boolean afrohetSkadimi() {
        return dataSkadimit.isAfter(LocalDate.now()) &&
                dataSkadimit.isBefore(LocalDate.now().plusMonths(3));
    }

    // Kontrollon nese stoku eshte i ulet
    public boolean stokUlet() {
        return sasia < 20;
    }

}

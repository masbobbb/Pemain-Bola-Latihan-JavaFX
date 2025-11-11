package Model;

/**
 *
 * @author AERO
 */
public class PemainBola {
    // Properti yang diubah/ditambahkan:
    private String id; // Menggantikan 'nim' untuk id/identitas unik
    private String namaLengkap; // Menggantikan 'nama'
    private String asalNegara;
    private String asalClub;

    // Konstruktor
    public PemainBola(String id, String namaLengkap, String asalNegara, String asalClub) {
        this.id = id;
        this.namaLengkap = namaLengkap;
        this.asalNegara = asalNegara;
        this.asalClub = asalClub;
    }

    // Getter
    public String getId() {
        return id;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getAsalNegara() {
        return asalNegara;
    }

    public String getAsalClub() {
        return asalClub;
    }
    
    // Setter
    public void setId(String id) {
        this.id = id;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public void setAsalNegara(String asalNegara) {
        this.asalNegara = asalNegara;
    }

    public void setAsalClub(String asalClub) {
        this.asalClub = asalClub;
    }
}
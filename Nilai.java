package nilai;
/**
 *
 * @author ASUS
 */
public class Nilai {
    String NIM;
    String Nama;
    double Absen, Tugas, UTS, UAS, nilaiAkhir;
    
    public Nilai(String NIM, String Nama, double Absen, double Tugas, double UTS, double UAS){
        this.NIM = NIM;
        this.Nama = Nama;
        this.Absen = Absen;
        this.Tugas = Tugas;
        this.UTS = UTS;
        this.UAS = UAS;
    }
    
    public void Nilai(){
        nilaiAkhir = (Absen * 10) / 100 + (Tugas * 20) / 100 + (UTS * 30) / 100 + (UAS * 40) / 100;
    }
    
    public void CetakNilai(){
        System.out.println("NIM         : " + NIM);
        System.out.println("Nama        : " + Nama);
        System.out.println("Nilai Absen : " + Absen);
        System.out.println("Nilai Tugas : " + Tugas);
        System.out.println("Nilai UTS   : " + UTS);
        System.out.println("Nilai UAS   : " + UAS);
        System.out.println("Nilai Akhir : " + nilaiAkhir);
    }
}

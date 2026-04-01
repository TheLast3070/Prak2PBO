public class percobaan3 {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen("Ganjar", "21551351356", "Teknik Elektro");
        Dosen dosen2 = new Dosen("Owok", "21551351357", "Teknik Mesin");
        dosen1.tampilkanData();
        System.out.println();
        dosen2.tampilkanData();
    }
}
class Dosen {
    String nama, nidn, prodi;
    public Dosen(String nama, String nidn, String prodi){
        this.nama = nama;
        this.nidn = nidn;
        this.prodi = prodi;
    }
    void tampilkanData(){
        System.out.println("Nama: " + nama);
        System.out.println("NIDN: " + nidn);
        System.out.println("Prodi: " + prodi);
    }
}

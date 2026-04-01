
public class percobaan1{
    public static void main(String[] args) {
        mahasiswa mhs1 = new mahasiswa("Ginda Ganteng", "124140135", "Teknik Informatika");
        System.out.println("Nama: " + mhs1.nama);
        System.out.println("NIM: " + mhs1.nim);
        System.out.println("Prodi: " + mhs1.prodi);
    }
}

public class mahasiswa {
    String nama, nim, prodi;
    public mahasiswa(String nama, String nim, String prodi){
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
    }
    void tampilkanInfo(){
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Prodi: " + prodi);
    }
}
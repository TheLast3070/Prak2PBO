public class percobaan4 {
    public static void main(String[] args) {
        MataKuliah mk1 = new MataKuliah("Pemrograman Berorientasi Objek", 4);
        MataKuliah mk2 = new MataKuliah("Strategi Algoritma", 3);
        mk1.tampilkanInfo();
        System.out.println();
        mk2.tampilkanInfo();
    }
}

class MataKuliah {
    String namaMK;
    int sks;

    public MataKuliah(String namaMK, int sks){
        this.namaMK = namaMK;
        this.sks = sks;
    }

    void tampilkanInfo(){
        System.out.println("Nama Mata Kuliah: " + namaMK);
        System.out.println("SKS: " + sks);
    }
}
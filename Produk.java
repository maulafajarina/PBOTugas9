package TugasPraktikum9;

public class Produk {
    String judul;
    String penulis;
    int halaman;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    String getInfoProduk() {
        return "Komik: " + judul + " oleh " + penulis + ", " + jumlahHalaman + " halaman";
    }
}

class Games extends Produk {
    int waktuMain;

    Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    String getInfoProduk() {
        return "Game: " + judul + " oleh " + penulis + ", " + waktuMain + " jam main";
    }
}




    


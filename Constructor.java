package TugasPraktikum9;

class Produk {
    String judul;
    String penulis;
    int jumlah;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

// Subclass Komik dengan jumlah halaman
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

// Subclass Games dengan waktu main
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




package TugasPraktikum9;

public class MainProduk {
    public static void main(String[] args) {
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto", 220);
        Games game1 = new Games("Blockblas", "Hungry Studio", 50);
        Komik komik2 = new Komik("One Piece", "Eiichiro Oda", 980);
        Games game2 = new Games("GTA V", "Rockstar Games", 120);

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}
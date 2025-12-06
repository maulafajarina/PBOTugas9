package TugasPraktikum9;

public class Main {
    public static void main(String[] args) {
        DuaKaki dua = new DuaKaki();
        EnamKaki enam = new EnamKaki();
        EmpatKaki empat = new EmpatKaki();
        DelapanKaki delapan = new DelapanKaki();

        System.out.println("Macam-macam hewan berdasarkan jumlah kaki:\n");

        dua.tampilkanContoh();
        System.out.println();
        enam.tampilkanContoh();
        System.out.println();
        empat.tampilkanContoh();
        System.out.println();
        delapan.tampilkanContoh();
    }
}
    


package TugasPraktikum9;


class Hewan {
    String jenisKaki;

    Hewan(String jenisKaki) {
        this.jenisKaki = jenisKaki;
    }

    void tampilkanJenis() {
        System.out.println("Hewan berkaki " + jenisKaki + ":");
    }
}

class DuaKaki extends Hewan {
    String[] contoh = {"Kangguru", "Ayam", "Bebek"};

    DuaKaki() {
        super("dua");
    }

    void tampilkanContoh() {
        tampilkanJenis();
        for (String h : contoh) {
            System.out.println("- " + h);
        }
    }
}

class EnamKaki extends Hewan {
    String[] contoh = {"Capung", "Nyamuk", "Kupu-kupu"};

    EnamKaki() {
        super("enam");
    }

    void tampilkanContoh() {
        tampilkanJenis();
        for (String h : contoh) {
            System.out.println("- " + h);
        }
    }
}

class EmpatKaki extends Hewan {
    String[] contoh = {"Kucing", "Anjing", "Kuda"};

    EmpatKaki() {
        super("empat");
    }

    void tampilkanContoh() {
        tampilkanJenis();
        for (String h : contoh) {
            System.out.println("- " + h);
        }
    }
}

class DelapanKaki extends Hewan {
    String[] contoh = {"Kepiting", "Belalang", "Laba-laba"};

    DelapanKaki() {
        super("delapan");
    }

    void tampilkanContoh() {
        tampilkanJenis();
        for (String h : contoh) {
            System.out.println("- " + h);
        }
    }
}



    
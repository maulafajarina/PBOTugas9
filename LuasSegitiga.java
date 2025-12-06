package TugasPraktikum9;

public class LuasSegitiga {
    protected int alas;
    protected int tinggi;
    
    LuasSegitiga(int alas, int tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
        
    }
    protected  int hitungLuasSegitiga(){
       return alas * tinggi; 
        
    }
    
}
class hitung {
    public static void main(String[] args) {
        LuasSegitiga segitiga = new LuasSegitiga(10, 5);
        int luas = segitiga.hitungLuasSegitiga();
        System.out.println("Luas segitiga: " + luas);
    }
}

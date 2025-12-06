package TugasPraktikum9;

public class Hewan2 {
     String nama_hewan;
     Hewan2(String nama_hewan){
         this.nama_hewan = nama_hewan;
     }
     void makan(){
         System.out.println("lagi makan ikan");
     }
    
}

class Kucing extends Hewan2 {
    Kucing(String nama_hewan){
        super(nama_hewan);
         
    }
    String display (){
        return "nama hewan" + nama_hewan;
    }
}

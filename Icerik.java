package Medya;

public abstract class Icerik {
    protected String baslik;
    protected int sureDakika;
    
    // Parametreli constructor
    public Icerik(String baslik, int sureDakika) {
        this.baslik = baslik;
        this.sureDakika = sureDakika;
    }

    // Gövdesi yok: her alt sınıf kendi oynatma biçimini yazmak ZORUNDA
    public abstract void oynat();

    // Ortak davranış: tüm alt sınıflar bunu aynen kullanır
    public void bilgileriYazdir() {
        System.out.println("Başlık: " + baslik);
        System.out.println("Süre: " + sureDakika + " dk");
    }
}

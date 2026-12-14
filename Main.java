package Medya;

public class Main {
    public static void main(String[] args) {
        // TODO 1: Nesneleri oluştur
        Sarki s1 = new Sarki("Gecenin Sesi", 4, "Deniz");
        Video v1 = new Video("Java Temelleri", 12, "EgitimTV");
        Podcast p1 = new Podcast("Yazilim Sohbetleri", 35, "Ayse");

        // TODO 2: Ortak üst tür dizisi (UPCASTING)
        Icerik[] icerikler = {s1, v1, p1};

        // TODO 3: İndirilebilenler (aynı nesneler, yeni nesne yok)
        Indirilebilir[] indirilecekler = {s1, v1};

        // TODO 4: Paylaşılabilenler
        Paylasilabilir[] paylasilacaklar = {v1, p1};

        // TODO 5: Oynatma
        System.out.println("--- OYNATMA ---");
        for (int i = 0; i < icerikler.length; i++) {
            icerikler[i].bilgileriYazdir();
            icerikler[i].oynat();
        }

        // TODO 6: İndirme
        System.out.println("--- İNDİRME ---");
        for (int i = 0; i < indirilecekler.length; i++) {
            indirilecekler[i].indir();
        }

        // TODO 7: Paylaşma
        System.out.println("--- PAYLAŞMA ---");
        for (int i = 0; i < paylasilacaklar.length; i++) {
            paylasilacaklar[i].paylas();
        }
    }
}

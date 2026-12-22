// Bir gunun adim sayisini ve adim hedefini tutar.
public class AdimKaydi extends GunlukKayit {
    private int adimSayisi;
    private int adimHedefi;

    // Yapici metot: tarih, adim sayisi ve hedefle yeni kayit olusturur.
    public AdimKaydi(String tarih, int adimSayisi, int adimHedefi) {
        super(tarih, "");
        setAdimSayisi(adimSayisi);
        setAdimHedefi(adimHedefi);
    }

    // Atilan adim sayisini dondurur.
    public int getAdimSayisi() {
        return adimSayisi;
    }

    // Adim hedefini dondurur.
    public int getAdimHedefi() {
        return adimHedefi;
    }

    // Adim sayisini degistirir. Negatif deger kabul etmez.
    public void setAdimSayisi(int adimSayisi) {
        if (adimSayisi < 0) {
            throw new IllegalArgumentException("Adim sayisi negatif olamaz.");
        }
        this.adimSayisi = adimSayisi;
    }

    // Hedefi degistirir. Hedef sifirdan buyuk olmalidir.
    public void setAdimHedefi(int adimHedefi) {
        if (adimHedefi <= 0) {
            throw new IllegalArgumentException("Adim hedefi sifirdan buyuk olmalidir.");
        }
        this.adimHedefi = adimHedefi;
    }

    // Mevcut adim sayisinin ustune yeni adim ekler.
    public void adimEkle(int miktar) {
        if (miktar <= 0) {
            throw new IllegalArgumentException("Eklenecek adim pozitif olmalidir.");
        }
        adimSayisi += miktar;
    }

    // Hedefin yuzde kaci tamamlandi? En fazla 100 dondurur.
    @Override
    public double ilerlemeHesapla() {
        return Math.min(100.0, adimSayisi * 100.0 / adimHedefi);
    }

    // Kaydi ekrana yazdirir.
    public void kayitGoster() {
        System.out.printf("Tarih: %s | Adim: %d/%d | Ilerleme: %.1f%%%n",
                tarih, adimSayisi, adimHedefi, ilerlemeHesapla());
    }
}

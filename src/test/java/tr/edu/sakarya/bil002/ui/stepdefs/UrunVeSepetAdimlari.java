package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.driver.DriverFactory;
import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.HeaderComponent;
import tr.edu.sakarya.bil002.ui.pages.InventoryPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UrunVeSepetAdimlari {

    private InventoryPage inventoryPage() {
        return new InventoryPage(DriverFactory.getDriver());
    }

    private CartPage cartPage() {
        return new CartPage(DriverFactory.getDriver());
    }

    private HeaderComponent header() {
        return new HeaderComponent(DriverFactory.getDriver());
    }

    @When("ürünler {string} seçeneğine göre sıralanır")
    public void urunlerSecenegineGoreSiralanir(String secenek) {
        inventoryPage().sirala(secenek);
    }

    @When("{string} ürünü sepete eklenir")
    public void urunuSepeteEklenir(String urunAdi) {
        inventoryPage().urunuSepeteEkle(urunAdi);
    }

    @When("sepet sayfasına gidilir")
    public void sepetSayfasinaGidilir() {
        header().sepeteGit();
        cartPage().sayfaYuklenmesiniBekle();
    }

    @When("{string} ürünü sepetten çıkarılır")
    public void urunuSepettenCikarilir(String urunAdi) {
        cartPage().urunuSepettenCikar(urunAdi);
    }

    @Then("ürün fiyatları küçükten büyüğe sıralı olmalıdır")
    public void urunFiyatlariKucuktenBuyugeSiraliOlmalidir() {
        List<Double> gercekFiyatlar = inventoryPage().urunFiyatlariniAl();
        assertFalse(gercekFiyatlar.isEmpty(), "Ürün fiyat listesi boş olmamalıydı.");

        List<Double> beklenenSirali = new ArrayList<>(gercekFiyatlar);
        Collections.sort(beklenenSirali);
        assertEquals(beklenenSirali, gercekFiyatlar,
                "Ürün fiyatları küçükten büyüğe sıralı değildi.");
    }

    @Then("listedeki ilk ürün {string} olmalıdır")
    public void listedekiIlkUrunOlmalidir(String beklenenIlkUrun) {
        List<String> urunler = inventoryPage().urunAdlariniAl();
        assertFalse(urunler.isEmpty(), "Ürün listesi boş olmamalıydı.");
        assertEquals(beklenenIlkUrun, urunler.get(0),
                "Sıralama sonrası ilk ürün beklenenden farklı.");
    }

    @Then("sepet rozetindeki ürün sayısı {int} olmalıdır")
    public void sepetRozetindekiUrunSayisiOlmalidir(int beklenenSayi) {
        assertEquals(beklenenSayi, header().sepetRozetSayisiniAl(),
                "Sepet rozet sayısı beklenenden farklı.");
    }

    @Then("sepette {string} ürünü bulunmalıdır")
    public void sepetteUrunuBulunmalidir(String urunAdi) {
        assertTrue(cartPage().sepettekiUrunAdlari().contains(urunAdi),
                "Ürün sepette bulunamadı: " + urunAdi);
    }

    @Then("sepette {string} ürünü bulunmamalıdır")
    public void sepetteUrunuBulunmamalidir(String urunAdi) {
        assertFalse(cartPage().sepettekiUrunAdlari().contains(urunAdi),
                "Çıkarılan ürün hala sepette görünüyor: " + urunAdi);
    }
}

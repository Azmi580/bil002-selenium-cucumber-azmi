package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.driver.DriverFactory;
import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutPage;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OdemeAdimlari {

    private CartPage cartPage() {
        return new CartPage(DriverFactory.getDriver());
    }

    private CheckoutPage checkoutPage() {
        return new CheckoutPage(DriverFactory.getDriver());
    }

    @When("ödeme adımına geçilir")
    public void odemeAdiminaGecilir() {
        cartPage().odemeyeGec();
        checkoutPage().bilgiFormuYuklenmesiniBekle();
    }

    @When("teslimat bilgileri {string}, {string}, {string} olarak doldurulup devam edilir")
    public void teslimatBilgileriDoldurulupDevamEdilir(String ad, String soyad, String postaKodu) {
        checkoutPage().teslimatBilgileriniGirVeDevamEt(ad, soyad, postaKodu);
    }

    @When("sipariş tamamlanır")
    public void siparisTamamlanir() {
        checkoutPage().siparisiTamamla();
    }

    @When("ödeme özetinden vazgeçilir")
    public void odemeOzetindenVazgecilir() {
        checkoutPage().ozetSayfasiniBekle();
        checkoutPage().iptalEt();
    }

    @Then("ödeme özetinde ara toplam ile vergi toplamı genel toplama eşit olmalıdır")
    public void odemeOzetindeTutarlarDogruOlmalidir() {
        checkoutPage().ozetSayfasiniBekle();
        BigDecimal araToplam = checkoutPage().araToplamiAl();
        BigDecimal vergi = checkoutPage().vergiyiAl();
        BigDecimal genelToplam = checkoutPage().genelToplamiAl();

        assertTrue(araToplam.compareTo(BigDecimal.ZERO) > 0,
                "Ara toplam sıfırdan büyük olmalıydı: " + araToplam);
        assertTrue(vergi.compareTo(BigDecimal.ZERO) > 0,
                "Vergi tutarı sıfırdan büyük olmalıydı: " + vergi);
        assertEquals(0, araToplam.add(vergi).compareTo(genelToplam),
                "Ara toplam (" + araToplam + ") + Vergi (" + vergi
                        + ") genel toplama (" + genelToplam + ") eşit olmalıydı.");
    }

    @Then("{string} sipariş onay mesajı görüntülenmelidir")
    public void siparisOnayMesajiGoruntulenmelidir(String beklenenMesaj) {
        assertEquals(beklenenMesaj, checkoutPage().siparisOnayBasliginiAl(),
                "Sipariş onay mesajı beklenenden farklı.");
    }

    @Then("ödeme formunda {string} hata mesajı görüntülenmelidir")
    public void odemeFormundaHataMesajiGoruntulenmelidir(String beklenenMesaj) {
        String gercekMesaj = checkoutPage().hataMesajiniAl();
        assertTrue(gercekMesaj.contains(beklenenMesaj),
                "Ödeme formu hata mesajı eşleşmedi. Beklenen: '" + beklenenMesaj
                        + "', Gerçekleşen: '" + gercekMesaj + "'");
    }
}
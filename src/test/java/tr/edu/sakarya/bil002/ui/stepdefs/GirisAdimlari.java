package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.driver.DriverFactory;
import tr.edu.sakarya.bil002.ui.pages.HeaderComponent;
import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GirisAdimlari {

    private LoginPage loginPage() {
        return new LoginPage(DriverFactory.getDriver());
    }

    private InventoryPage inventoryPage() {
        return new InventoryPage(DriverFactory.getDriver());
    }

    private HeaderComponent header() {
        return new HeaderComponent(DriverFactory.getDriver());
    }

    @Given("giriş sayfası açıktır")
    public void girisSayfasiAciktir() {
        loginPage().ac();
    }

    @When("{string} kullanıcı adı ve {string} şifresi ile giriş yapılır")
    public void kullaniciAdiVeSifreIleGirisYapilir(String kullaniciAdi, String sifre) {
        loginPage().girisYap(kullaniciAdi, sifre);
    }

    @And("yan menüden oturum kapatılır")
    public void yanMenudenOturumKapatilir() {
        header().cikisYap();
    }

    @And("hata mesajı kapatma düğmesine tıklanır")
    public void hataMesajiKapatmaDugmesineTiklanir() {
        loginPage().hataMesajiniKapat();
    }

    @Then("ürünler sayfası görüntülenmelidir")
    public void urunlerSayfasiGoruntulenmelidir() {
        assertTrue(inventoryPage().sayfadaMi(),
                "Giriş sonrası ürünler (/inventory.html) sayfası açılmalıydı");
    }

    @Then("kullanıcı giriş sayfasına yönlendirilmelidir")
    public void kullaniciGirisSayfasinaYonlendirilmelidir() {
        assertTrue(loginPage().girisFormuGorunurMu(),
                "Oturum kapatıldıktan sonra giriş formu görünür olmalıydı.");
    }

    @Then("{string} hata mesajı görüntülenmelidir")
    public void hataMesajiGoruntulenmelidir(String beklenenMesaj) {
        String gercekMesaj = loginPage().hataMesajiniAl();
        assertTrue(gercekMesaj.contains(beklenenMesaj),
                "Beklenen hata mesajı bulunamadı. Beklenen: '" + beklenenMesaj
                        + "', Gerçekleşen: '" + gercekMesaj + "'");
    }

    @Then("hata mesajı artık görünmemelidir")
    public void hataMesajiArtikGorunmemelidir() {
        assertTrue(loginPage().hataMesajiKapandiMi(),
                "Kapatma düğmesine basıldıktan sonra hata kutusu kaybolmalıydı.");
    }
}

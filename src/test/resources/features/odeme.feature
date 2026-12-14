Feature: Ödeme Akışı ve Sipariş Doğrulaması
  Kullanıcı sepetteki ürünlerle siparişi uçtan uca tamamlayabilmeli,
  vergi dahil toplam tutarı doğru görmeli, eksik bilgilerde uyarı almalı
  ve iptal ettiğinde sepeti korunmalıdır

  Background:
    Given giriş sayfası açıktır
    And "standard_user" kullanıcı adı ve "secret_sauce" şifresi ile giriş yapılır
    And ürünler sayfası görüntülenmelidir

  Scenario: İki ürünle uçtan uca sipariş tamamlanmalı ve vergi dahil toplam tutar doğru hesaplanmalı
    When "Sauce Labs Backpack" ürünü sepete eklenir
    And "Sauce Labs Bike Light" ürünü sepete eklenir
    And sepet sayfasına gidilir
    And ödeme adımına geçilir
    And teslimat bilgileri "Ali", "Yılmaz", "54050" olarak doldurulup devam edilir
    Then ödeme özetinde ara toplam ile vergi toplamı genel toplama eşit olmalıdır
    When sipariş tamamlanır
    Then "Thank you for your order!" sipariş onay mesajı görüntülenmelidir
    And sepet rozetindeki ürün sayısı 0 olmalıdır

  Scenario Outline: Ödeme bilgi formunda zorunlu alanlar boş bırakıldığında hata verilmeli
    When "Sauce Labs Backpack" ürünü sepete eklenir
    And sepet sayfasına gidilir
    And ödeme adımına geçilir
    And teslimat bilgileri "<ad>", "<soyad>", "<postaKodu>" olarak doldurulup devam edilir
    Then ödeme formunda "<beklenenMesaj>" hata mesajı görüntülenmelidir

    Examples:
      | ad  | soyad  | postaKodu | beklenenMesaj           |
      |     | Yılmaz | 54050     | First Name is required  |
      | Ali |        | 54050     | Last Name is required   |
      | Ali | Yılmaz |           | Postal Code is required |

  Scenario: Ödeme özeti ekranında iptal edilince ürünler sayfasına dönülmeli ve sepet korunmalı
    When "Sauce Labs Backpack" ürünü sepete eklenir
    And sepet sayfasına gidilir
    And ödeme adımına geçilir
    And teslimat bilgileri "Ali", "Yılmaz", "54050" olarak doldurulup devam edilir
    And ödeme özetinden vazgeçilir
    Then ürünler sayfası görüntülenmelidir
    And sepet rozetindeki ürün sayısı 1 olmalıdır


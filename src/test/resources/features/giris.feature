Feature: Kullanıcı Girişi ve Oturum Yönetimi
  Kullanıcı geçerli bilgilerle sisteme giriş yapabilmeli, oturumunu kapatabilmeli
  ve geçersiz giriş denemelerinde uygun hata mesajlarını görmelidir

  Background:
    Given giriş sayfası açıktır

  Scenario: Geçerli kullanıcı bilgileri ile başarılı giriş
    When "standard_user" kullanıcı adı ve "secret_sauce" şifresi ile giriş yapılır
    Then ürünler sayfası görüntülenmelidir

  Scenario: Giriş yapan kullanıcı yan menüden oturumu kapatabilmeli
    When "standard_user" kullanıcı adı ve "secret_sauce" şifresi ile giriş yapılır
    And yan menüden oturum kapatılır
    Then kullanıcı giriş sayfasına yönlendirilmelidir

  Scenario Outline: Geçersiz veya eksik bilgilerle giriş reddedilir
    When "<kullanici>" kullanıcı adı ve "<sifre>" şifresi ile giriş yapılır
    Then "<beklenenMesaj>" hata mesajı görüntülenmelidir

    Examples:
      | kullanici       | sifre        | beklenenMesaj                                               |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out.                       |
      | standard_user   | yanlis_sifre | Username and password do not match any user in this service |
      |                 | secret_sauce | Username is required                                        |
      | standard_user   |              | Password is required                                        |

  Scenario: Hata mesajı kapatma düğmesi uyarı kutusunu gizlemeli
    When "standard_user" kullanıcı adı ve "yanlis_sifre" şifresi ile giriş yapılır
    And hata mesajı kapatma düğmesine tıklanır
    Then hata mesajı artık görünmemelidir


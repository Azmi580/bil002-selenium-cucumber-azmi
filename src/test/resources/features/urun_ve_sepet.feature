Feature: Ürün Sıralama ve Sepet Yönetimi
  Giriş yapmış kullanıcı ürünleri farklı kriterlere göre sıralayabilmeli,
  sepete birden fazla ürün ekleyip çıkarabilmelidir

  Background:
    Given giriş sayfası açıktır
    And "standard_user" kullanıcı adı ve "secret_sauce" şifresi ile giriş yapılır
    And ürünler sayfası görüntülenmelidir

  Scenario: Ürünler fiyata göre artan sırada listelenebilmeli
    When ürünler "Price (low to high)" seçeneğine göre sıralanır
    Then ürün fiyatları küçükten büyüğe sıralı olmalıdır

  Scenario Outline: Sıralama seçeneğine göre ilk ürün doğru gelmelidir
    When ürünler "<secenek>" seçeneğine göre sıralanır
    Then listedeki ilk ürün "<ilkUrun>" olmalıdır

    Examples:
      | secenek             | ilkUrun                           |
      | Name (A to Z)       | Sauce Labs Backpack               |
      | Name (Z to A)       | Test.allTheThings() T-Shirt (Red) |
      | Price (high to low) | Sauce Labs Fleece Jacket          |

  Scenario: Birden fazla ürün sepete eklendiğinde rozet ve sepet içeriği güncellenmeli
    When "Sauce Labs Backpack" ürünü sepete eklenir
    And "Sauce Labs Bike Light" ürünü sepete eklenir
    Then sepet rozetindeki ürün sayısı 2 olmalıdır
    When sepet sayfasına gidilir
    Then sepette "Sauce Labs Backpack" ürünü bulunmalıdır
    And sepette "Sauce Labs Bike Light" ürünü bulunmalıdır

  Scenario: Sepetten ürün çıkarıldığında liste ve rozet güncellenmeli
    When "Sauce Labs Backpack" ürünü sepete eklenir
    And "Sauce Labs Bike Light" ürünü sepete eklenir
    And sepet sayfasına gidilir
    And "Sauce Labs Backpack" ürünü sepetten çıkarılır
    Then sepette "Sauce Labs Backpack" ürünü bulunmamalıdır
    And sepette "Sauce Labs Bike Light" ürünü bulunmalıdır
    And sepet rozetindeki ürün sayısı 1 olmalıdır


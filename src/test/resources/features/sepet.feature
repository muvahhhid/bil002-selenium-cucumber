Feature: Sepet yönetimi
  Background:
    Given standart kullanıcı olarak giriş yaptım
    When sırt çantasını sepete eklerim

  Scenario: Sepet sayacı güncellenir
    Then sepet sayacı bir ürün gösterir

  Scenario: Seçilen ürün sepette görünür
    When sepeti açarım
    Then sepette sırt çantasını görürüm

  Scenario: Son ürün çıkarılınca sepet boşalır
    When sepeti açarım
    And sırt çantasını sepetten çıkarırım
    Then sepet boş görünür

Feature: Sipariş tamamlama
  Background:
    Given sırt çantası için teslimat formunu açtım

  Scenario: Geçerli bilgilerle sipariş tamamlanır
    When teslimat bilgilerini "54000" posta koduyla gönderirim
    And siparişi onaylarım
    Then sipariş onayını görürüm

  Scenario: Posta kodu olmadan devam edilemez
    When teslimat bilgilerini "" posta koduyla gönderirim
    Then posta kodu uyarısını görürüm

  Scenario: Teslimat formu iptal edilince sepet korunur
    When teslimat formundan vazgeçerim
    Then sepette sırt çantasını görürüm
    And sepet sayacı bir ürün gösterir

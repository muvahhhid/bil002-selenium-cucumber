Feature: Mağazaya giriş
  Background:
    Given giriş sayfasını açarım

  Scenario: Geçerli bilgilerle giriş
    When "standard_user" ve "secret_sauce" ile giriş yaparım
    Then ürün kataloğunu görürüm

  Scenario Outline: Eksik veya yanlış bilgilerle giriş reddedilir
    When "<kullanici>" ve "<sifre>" ile giriş yaparım
    Then giriş uyarısı "<mesaj>" içerir

    Examples:
      | kullanici     | sifre        | mesaj                              |
      |               | secret_sauce | Username is required               |
      | standard_user |              | Password is required               |
      | standard_user | yanlis       | Username and password do not match |

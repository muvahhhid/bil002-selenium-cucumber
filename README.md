# BIL 002 • SauceDemo web testleri

[SauceDemo](https://www.saucedemo.com/) herkese açık demo kullanıcıları ile ürün seçimi ve sipariş akışlarını gerçek ödeme yapmadan sınamaya imkân verir. Otomasyon Chrome üzerinde çalışır. Testler yalnızca sitenin demo verilerini kullanır.

## Çalıştırma

JDK 17, Maven, Google Chrome ve internet bağlantısı gerekir. Komutları pom.xml dosyasının bulunduğu dizinde çalıştırın. İlk çalıştırmada Maven bağımlılıkları indirir ve Selenium Manager sürücüyü hazırlar.

| Amaç | Komut |
|---|---|
| Tarayıcı görünür | `mvn test` |
| Arka planda | `mvn test "-Dheadless=true"` |
| Tarayıcı açmadan adımları kontrol etme | `mvn test "-Dcucumber.execution.dry-run=true"` |

Son komut yalnızca senaryo ve adım eşleşmelerini kontrol eder. Tarayıcı testlerinin yerine geçmez.

## Senaryolar

| Dosya | Çalıştırma sayısı | Kapsam |
|---|---:|---|
| giris.feature | 4 | Geçerli giriş, eksik ad, eksik parola, yanlış parola |
| sepet.feature | 3 | Ürün sayacı, seçilen ürün, son ürünü çıkarma |
| siparis.feature | 3 | Sipariş onayı, boş posta kodu, iptal sonrası sepetin korunması |

Her senaryo ayrı bir Chrome oturumu açar. StoreSteps iş adımlarını LoginPage, InventoryPage, CartPage ve CheckoutPage nesnelerine iletir. WebDriverWait ilgili öğenin görünmesini, tıklanabilmesini veya sepetin boşalmasını bekler.

## Sonuçlar

Çalıştırma sonrası `target/cucumber.html` dosyasını tarayıcıda açın. Başarısız senaryoların ekran görüntüleri rapora eklenir. GitHub Actions da testleri başsız Chrome ile çalıştırır ve HTML raporunu saklar.

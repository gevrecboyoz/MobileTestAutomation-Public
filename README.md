# MobileTestAutomation — AI Destekli UI Test Automation Framework - MigrosOne

**TR** | [EN](#english)

---
Baturay ÇAĞLASIN
Her hakkı saklıdır.

---

## Türkçe

### Proje Nedir?
Kotlin + Jetpack Compose ile yazılmış MigrosOne Android uygulaması için
Compose UI Test framework'ü. Kullanıcı kayıt ve giriş akışlarını test eder.
CI/CD pipeline'ına entegre Claude API ile test sonuçları otomatik analiz edilir.

### Teknolojiler
- **Dil:** Kotlin
- **Test Framework:** Compose UI Test (Espresso altyapısı)
- **Mimari:** Page Object Model (POM)
- **Raporlama:** JUnit HTML + Allure
- **CI/CD:** GitHub Actions
- **Test Verisi:** JSON (TestDataReader) + UUID tabanlı dinamik data (TestDataFactory)
- **AI Entegrasyonu:** Claude API — test sonuçlarını otomatik analiz eder, kök neden raporu üretir

### Proje Yapısı

**androidTest/**
- `base/BaseTest.kt` → Tüm testlerin base class'ı (@Before temizlik, @After screenshot)
- `pages/InitialPage.kt` → Ana ekran
- `pages/SignInPage.kt` → Giriş ekranı
- `pages/SignUpPage.kt` → Kayıt ekranı
- `pages/SignUpSuccessPage.kt` → Kayıt başarı ekranı
- `pages/ProfilePage.kt` → Profil ekranı
- `tests/TC001_SignUpTest.kt` → Kayıt akışı (P1)
- `tests/TC002_SignInTest.kt` → Giriş akışı (P1)
- `tests/TC003_ValidationTest.kt` → Validasyon + Known Bugs (P2)
- `util/TestDataFactory.kt` → UUID tabanlı dinamik test verisi
- `util/TestDataReader.kt` → JSON'dan test verisi okur
- `assets/test_data.json` → Sabit test verileri

**testRunner/**
- `AllTestsSuite.kt` → Tüm testleri tek seferde koşar

**scripts/**
- `ai_analyzer.py` → Claude API ile test sonuç analizi

### Tespit Edilen Defect'ler
| ID | Ekran | Sorun | Durum |
|---|---|---|---|
| DEFECT-001 | SignUpScreen | Boş alan validasyonu yok | Open |
| DEFECT-002 | SignUpScreen | Email format validasyonu yok | Open |

> İlgili testler `@Ignore` ile işaretlenmiştir. Bug fix sonrası aktifleştirilecek.

---

### Testleri Çalıştırma

#### Tüm testler (terminal)
```bash
./gradlew connectedAndroidTest
```

#### Android Studio'dan
`AllTestsSuite` → sağ tıkla → **Run**

---

### Raporlar

#### JUnit HTML Raporu
Testler koştuktan sonra otomatik üretilir:
```
app/build/reports/androidTests/connected/debug/index.html
```
Dosyayı browser'da aç.

#### Allure Raporu
**1. Allure kur (ilk seferinde):**
```bash
brew install allure
```

**2. Testleri koş:**
```bash
./gradlew connectedAndroidTest
```

**3. Raporu üret ve aç:**
```bash
allure generate app/build/outputs/androidTest-results/connected/debug/ \
  -o allure-report --clean && allure open allure-report
```

---

### Fail Durumunda Screenshot
Test fail olduğunda screenshot otomatik alınır:
```
/sdcard/Android/data/com.migrosone.mobiletestautomation/files/screenshots/
```
Android Studio'dan görmek için:
```
View → Tool Windows → Device Explorer → sdcard/Android/data/...
```

---

### AI Test Analizi
Her CI koşumundan sonra Claude API otomatik devreye girer:
- Fail olan testleri analiz eder
- Kök neden raporu üretir
- Çözüm önerileri sunar
- GitHub Actions log'larında görüntülenir

Script: `scripts/ai_analyzer.py`

---

### CI/CD
Her `push` ve `pull_request`'te GitHub Actions otomatik çalışır.
Repo → **Actions** sekmesinden takip edilebilir.

Pipeline adımları:
1. Java 17 kurulumu
2. Emulator başlatma
3. UI testleri koşma
4. Test sonuçlarını artifact olarak yükleme
5. **Claude API ile AI analizi**

---
---

## English <a name="english"></a>

# MobileTestAutomation — AI-Powered UI Test Automation Framework - MigrosOne

**TR** | [EN](#english)

---
Baturay ÇAĞLASIN
All rights reserved.

---

### What is this project?
UI test automation framework for an MigrosOne Android app built with Kotlin + Jetpack Compose.
Tests cover user registration and login flows.
Claude API is integrated into the CI/CD pipeline to automatically analyze test results.

### Tech Stack
- **Language:** Kotlin
- **Test Framework:** Compose UI Test (Espresso-based)
- **Architecture:** Page Object Model (POM)
- **Reporting:** JUnit HTML + Allure
- **CI/CD:** GitHub Actions
- **Test Data:** JSON (TestDataReader) + UUID-based dynamic data (TestDataFactory)
- **AI Integration:** Claude API — automatically analyzes test results and generates root cause reports

### Project Structure

**androidTest/**
- `base/BaseTest.kt` → Base class for all tests (@Before cleanup, @After screenshot)
- `pages/InitialPage.kt` → Initial screen
- `pages/SignInPage.kt` → Sign In screen
- `pages/SignUpPage.kt` → Sign Up screen
- `pages/SignUpSuccessPage.kt` → Sign Up success screen
- `pages/ProfilePage.kt` → Profile screen
- `tests/TC001_SignUpTest.kt` → Sign Up flow (P1)
- `tests/TC002_SignInTest.kt` → Sign In flow (P1)
- `tests/TC003_ValidationTest.kt` → Validation + Known Bugs (P2)
- `util/TestDataFactory.kt` → UUID-based dynamic test data
- `util/TestDataReader.kt` → Reads test data from JSON
- `assets/test_data.json` → Static test data

**testRunner/**
- `AllTestsSuite.kt` → Runs all tests at once

**scripts/**
- `ai_analyzer.py` → Test result analysis via Claude API

### Known Defects
| ID | Screen | Issue | Status |
|---|---|---|---|
| DEFECT-001 | SignUpScreen | No empty field validation | Open |
| DEFECT-002 | SignUpScreen | No email format validation | Open |

> Related tests are marked with `@Ignore` and will be activated after bug fix.

---

### Running Tests

#### All tests (terminal)
```bash
./gradlew connectedAndroidTest
```

#### From Android Studio
`AllTestsSuite` → right click → **Run**

---

### Reports

#### JUnit HTML Report
Generated automatically after test run:
```
app/build/reports/androidTests/connected/debug/index.html
```
Open in browser.

#### Allure Report
**1. Install Allure (first time only):**
```bash
brew install allure
```

**2. Run tests:**
```bash
./gradlew connectedAndroidTest
```

**3. Generate and open report:**
```bash
allure generate app/build/outputs/androidTest-results/connected/debug/ \
  -o allure-report --clean && allure open allure-report
```

---

### Screenshot on Failure
Screenshots are captured automatically on test failure:
```
/sdcard/Android/data/com.migrosone.mobiletestautomation/files/screenshots/
```

---

### AI Test Analysis
After every CI run, Claude API automatically:
- Analyzes failed tests
- Generates root cause reports
- Suggests fixes
- Results visible in GitHub Actions logs

Script: `scripts/ai_analyzer.py`

---

### CI/CD
GitHub Actions runs automatically on every `push` and `pull_request`.
Monitor from repo → **Actions** tab.

Pipeline steps:
1. Java 17 setup
2. Emulator launch
3. Run UI tests
4. Upload test results as artifact
5. **AI analysis via Claude API**

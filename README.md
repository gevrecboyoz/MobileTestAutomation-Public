# MobileTestAutomation — UI Test Framework

**TR** | [EN](#english)

---
Baturay ÇAĞLASIN 
Her hakkı saklıdır. 

## Türkçe

### Proje Nedir?
Kotlin + Jetpack Compose ile yazılmış Android uygulaması için
Compose UI Test framework'ü. Kullanıcı kayıt ve giriş akışlarını test eder.

### Teknolojiler
- **Dil:** Kotlin
- **Test Framework:** Compose UI Test (Espresso altyapısı)
- **Mimari:** Page Object Model (POM)
- **Raporlama:** JUnit HTML + Allure
- **CI/CD:** GitHub Actions
- **Test Verisi:** JSON (TestDataReader) + UUID tabanlı dinamik data (TestDataFactory)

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

```bash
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

```bash
/sdcard/Android/data/com.migrosone.mobiletestautomation/files/screenshots/
```

---
---

## English <a name="english"></a>

**TR** | [EN](#english)

---
Baturay ÇAĞLASIN
All rights reserved.

### What is this project?
UI test framework for an Android app built with Kotlin + Jetpack Compose.
Tests cover user registration and login flows.

### Tech Stack
- **Language:** Kotlin
- **Test Framework:** Compose UI Test (Espresso-based)
- **Architecture:** Page Object Model (POM)
- **Reporting:** JUnit HTML + Allure
- **CI/CD:** GitHub Actions
- **Test Data:** JSON (TestDataReader) + UUID-based dynamic data (TestDataFactory)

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
```bash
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
```bash
/sdcard/Android/data/com.migrosone.mobiletestautomation/files/screenshots/
```


### CI/CD
GitHub Actions runs automatically on every `push` and `pull_request`.
Monitor from repo → **Actions** tab.
# CurrencyConverter (QuickCurrency) - Описание проекта

## Общая информация

**Название проекта**: CurrencyConverter (QuickCurrency)  
**Тип проекта**: Kotlin Multiplatform Mobile Application  
**Платформы**: Android, iOS  
**Package ID**: `com.quickapplications.quickcurrency` (prod), `com.quickapplications.quickcurrency.dev` (dev)

## Архитектура и технологии

### Основной стек
- **Язык**: Kotlin 1.9.23
- **UI Framework**: Jetpack Compose Multiplatform 1.6.8
- **Архитектура**: MVVM (Model-View-ViewModel)
- **DI**: Koin 3.5.6
- **Навигация**: Compose Navigation 2.7.0-alpha07
- **Корутины**: Kotlin Coroutines 1.8.0
- **Сериализация**: Kotlinx Serialization 1.6.3
- **HTTP клиент**: Ktor Client 2.3.10
- **Локальное хранилище**: 
  - KStore 0.8.0 (для файлов)
  - Multiplatform Settings 1.1.1 (для настроек)
- **Большие числа**: Bignum 0.3.8
- **Дата/время**: Kotlinx DateTime 0.6.0-RC.2

### Firebase сервисы (GitLive SDK 1.13.0)
- Firebase Crashlytics
- Firebase Remote Config
- Firebase Storage (для хранения курсов валют)
- Firebase Firestore
- Firebase Analytics (только Android)

### Монетизация
- **Google Play Billing** 7.0.0 (для Google Play версии)
- **RuStore Billing** 6.1.0 (для RuStore версии)
- **Yandex Ads** 7.3.0 (только Android)
- Premium подписки: Always, Monthly, Yearly

### Android специфичные зависимости
- Min SDK: 24
- Target SDK: 34
- Compile SDK: 34
- Java: 17

## Структура проекта

### Основные модули

#### `/composeApp` - Основное приложение
- **commonMain**: Общий код для всех платформ
  - UI компоненты и экраны
  - Бизнес-логика и ViewModels
  - Репозитории и Data Sources
  - DI модули
- **androidMain**: Android-специфичный код
  - Application класс
  - Android-специфичные реализации
  - Yandex Ads интеграция
- **iosMain**: iOS-специфичный код
  - MainViewController
  - iOS-специфичные реализации

#### `/updaterApp` - Приложение для обновления курсов валют
- **updater-module**: Общий модуль с логикой обновления
- **android-app**: Android приложение для обновления
- **console-app**: Консольное приложение (закомментировано)

#### `/iosApp` - iOS обертка
- SwiftUI точка входа
- Конфигурация Firebase для Dev/Prod

## Архитектура кода

### Слои приложения

#### 1. **UI Layer** (`ui/`)
- **Экраны**: 
  - `splash/` - Splash экран
  - `main/` - Главный экран с конвертером
  - `rates/` и `rates2/` - Экран списка валют
  - `ratesSearchBar/` - Поиск валют
  - `premium/` - Экран Premium подписки
  - `themeSettings/` - Настройки темы
  - `languageSettings/` - Настройки языка
  - `information/` - Информационный экран
  - `test/`, `testBilling/`, `testYandexAds/` - Тестовые экраны
- **Компоненты**: Переиспользуемые UI компоненты
- **Theme**: Система тем с поддержкой светлой/темной темы и кастомных цветов

#### 2. **Domain/Repository Layer** (`data/repository/`)
- `rates/` - Репозиторий курсов валют
- `billing/` - Репозиторий биллинга
- `premium/` - Репозиторий Premium статуса
- `ads/` - Репозиторий рекламы
- `theme/` - Репозиторий темы
- `language/` - Репозиторий языка
- `remoteSettings/` - Репозиторий удаленных настроек
- `app/` - Репозиторий настроек приложения

#### 3. **Data Layer**
- **Local Data Sources** (`data/localDataSource/`):
  - Хранение в KStore и Multiplatform Settings
  - Кэширование курсов валют
  - Локальные настройки
- **Remote Data Sources** (`data/remoteDataSource/`):
  - `ratesStorageImpl/` - Получение курсов из Firebase Storage
  - `ratesInterface/` - Интерфейс для получения курсов
  - `remoteConfig/` - Firebase Remote Config

#### 4. **Core Layer** (`core/`)
- Общие утилиты
- Базовые классы (BaseViewModel)
- UI компоненты (кнопки, текстовые поля)
- Система ресурсов (Resource pattern)
- Логирование (Napier)

### DI модули (`di/`)
- `AppModule.kt` - Главный модуль, объединяющий все остальные
- `DataModule.kt` - Модули данных (репозитории, data sources)
- `DomainModule.kt` - Доменные модули
- `UiModule.kt` - UI модули
- `PlatformModules.kt` - Платформо-специфичные модули

## Основной функционал

### Конвертация валют
- Получение курсов валют из Firebase Storage
- Кэширование курсов локально (обновление раз в час)
- Поддержка множества валют
- Поиск валют по коду и названию
- Закрепление валют в списке
- Переупорядочивание валют (drag & drop)
- Конвертация с использованием больших чисел (Bignum)

### Premium функционал
- Три типа подписок: Always (разовая покупка), Monthly, Yearly
- Поддержка Google Play Billing и RuStore Billing
- Восстановление покупок
- Отключение рекламы для Premium пользователей
- Управление Premium статусом через Remote Config

### Реклама (только Android)
- Yandex Ads интеграция
- App Open Ads
- Interstitial Ads
- Управление показом рекламы через Remote Config

### Темы
- Светлая/темная тема
- Кастомные цвета темы
- Динамические цвета (Material You)
- Сохранение настроек темы

### Локализация
- Поддержка языков: русский, английский, испанский, португальский, китайский, бенгальский
- Локализованные названия валют
- Настройка языка в приложении

### Удаленные настройки (Firebase Remote Config)
- Настройки Premium экрана
- Управление рекламой
- Условия показа различных элементов (Conditions)
- Версионирование настроек

## Product Flavors

### По режиму (modeDimensionName)
- **prod**: Production версия
- **dev**: Development версия (с суффиксом `.dev` в package ID)

### По магазину (storeDimensionName)
- **apk**: APK версия (без биллинга)
- **googleplay**: Google Play версия (с Google Play Billing)
- **googlePlayLite**: Google Play Lite версия (без рекламы и биллинга, для публикации в странах кроме России)
- **rustore**: RuStore версия (с RuStore Billing)

## Особенности реализации

### Получение курсов валют
1. **Основной источник**: Firebase Storage
   - Файлы хранятся в формате `{timestamp}.json`
   - Выбирается самый свежий файл
2. **Резервные источники** (в updaterApp):
   - CurrencyAPI.com
   - Центральный банк России (CBR)
3. **Кэширование**: Локальное кэширование с обновлением раз в час

### Работа с большими числами
- Использование библиотеки Bignum для точных вычислений
- Поддержка очень больших сумм конвертации

### Система условий (Conditions)
- Условный показ элементов UI
- Управление через Remote Config
- Проверка различных параметров (Premium статус, версия приложения и т.д.)

### Логирование
- Использование Napier для логирования
- Различные DEBUG_TAG для разных модулей
- Логирование только в debug режиме

## Тестовые экраны
- `test/` - Тестирование жестов и переупорядочивания
- `testBilling/` - Тестирование биллинга
- `testYandexAds/` - Тестирование Yandex Ads

## Важные файлы и пути

### Точка входа
- `composeApp/src/commonMain/kotlin/App.kt` - Главная функция приложения
- `composeApp/src/commonMain/kotlin/com/easyapps/currencyConverter/ui/root/RootScreen.kt` - Корневой экран с навигацией

### Конфигурация
- `build.gradle.kts` - Корневой build файл
- `composeApp/build.gradle.kts` - Build файл основного приложения
- `gradle/libs.versions.toml` - Версии зависимостей
- `keystore.properties` - Настройки подписи (не в репозитории)

### iOS
- `iosApp/iosApp/iOSApp.swift` - Точка входа iOS
- `iosApp/iosApp/ContentView.swift` - SwiftUI обертка
- `iosApp/iosApp/MainViewController.kt` - Kotlin ViewController

## Зависимости от внешних сервисов

1. **Firebase**:
   - Crashlytics для отслеживания ошибок
   - Remote Config для удаленных настроек
   - Storage для хранения курсов валют
   - Firestore для данных (если используется)
   - Analytics (только Android)

2. **API для курсов валют**:
   - Firebase Storage (основной источник)
   - CurrencyAPI.com (резервный, в updaterApp)
   - CBR API (резервный, в updaterApp)

3. **Монетизация**:
   - Google Play Billing API
   - RuStore Billing API
   - Yandex Ads SDK

## Особенности разработки

### Мультиплатформенность
- Большая часть кода в `commonMain`
- Платформо-специфичный код в `androidMain` и `iosMain`
- Использование expect/actual для платформо-специфичных реализаций

### Версионирование
- Версия указывается в `composeApp/build.gradle.kts`
- Имя APK формируется автоматически: `QuickCurrency_{versionName}_{versionCode}_{store}_{mode}_{buildType}.apk`

### Подпись
- Используется keystore: `QuickAppsKeystore.jks`
- Настройки в `keystore.properties` (не в репозитории)

## Полезные команды

### Сборка
```bash
# Android Debug
./gradlew :composeApp:assembleApkDevDebug

# Android Release
./gradlew :composeApp:assembleGoogleplayProdRelease

# Android Release GooglePlayLite (без рекламы и биллинга)
./gradlew :composeApp:assembleGooglePlayLiteProdRelease

# iOS Framework
./gradlew :composeApp:linkDebugFrameworkIosArm64
```

## Примечания

- Проект использует Kotlin Multiplatform для максимального переиспользования кода
- Firebase интеграция через GitLive SDK для кросс-платформенной поддержки
- Поддержка двух магазинов приложений (Google Play и RuStore) с разными биллингами
- Система тестовых экранов для отладки различных компонентов
- Гибкая система тем с поддержкой Material You
- Удаленное управление настройками через Firebase Remote Config


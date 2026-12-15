# Итоговый проект по дисциплине «Тестирование»

## Разработка сервиса по автоматизации UI-тестирования

Учебный проект с веб- и мобильными UI-тестами. Веб-тесты проверяют сайт Банка России, мобильные – официальное Android-приложение Wikipedia.

Проект использует Java, Maven, Selenium WebDriver, Appium и TestNG. Локаторы и действия со страницами вынесены в Page Object. Для ожидания элементов используются явные ожидания `WebDriverWait`. Фиксированных пауз и неявных ожиданий нет.

## Сценарии

### Веб: Банк России

1. Открытие главной страницы, в рамках которого проверяются основное содержимое и заголовок вкладки.
2. Открытие раздела «О Банке России» и переход в «Историю», в рамках которых проверяются описание банка, заголовки и URL обеих страниц.
3. Поиск по запросу «Ключевая ставка», посредством которого проверяются страница и наличие результатов.
4. Открытие официальных курсов валют, где проверяются таблица, названия столбцов и строка доллара США.

### Мобильное приложение: Wikipedia

1. Открытие главного экрана, в рамках которого проверяются раздел Home и кнопка Search.
2. Поиск статьи Moscow и открытие первого результата – проверяется заголовок статьи.
3. Поиск статьи Moscow и прокрутка до раздела History – проверяется видимость раздела.

Первый запуск приложения, сезонный экран Year in Review и поисковая подсказка обрабатываются автоматически. Перед тестом выполняется возврат на главный экран, если приложение было закрыто на статье или в результатах поиска. Тесты рассчитаны строго на английский язык интерфейса Wikipedia.

## Требования

Для веб-тестов:

- JDK 17 или новее;
- Maven 3.9 или новее;
- Google Chrome;
- доступ к https://www.cbr.ru без VPN и сетевых фильтров, которые мешают загрузке сайта.

Дополнительно для мобильных тестов:

- Node.js и npm;
- Appium Server с драйвером UiAutomator2;
- Android Studio и Android SDK, включая `platform-tools` и `emulator`;
- запущенный Android-эмулятор;
- APK Wikipedia из официального источника, установленный с пакетом `org.wikipedia`.

Зависимости Java загружаются Maven. ChromeDriver автоматически настраивается через WebDriverManager, отдельно скачивать его не нужно.

Проверенная конфигурация: Java 25.0.1, Maven 3.9.12, Chrome 159, Appium 4.1.0, UiAutomator2 10.8.6, Android API 37. Проект компилируется с `maven.compiler.release=17`.

## Подготовка Android

Создать и запустить эмулятор через **Device Manager** в Android Studio. Затем в терминале macOS указать путь к Android SDK, если он ещё не добавлен в окружение:

```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
```

### Настройка Android SDK в Windows

Если проект запускается в Windows, задать те же переменные можно в PowerShell:

```powershell
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$env:Path = "$env:ANDROID_HOME\platform-tools;$env:ANDROID_HOME\emulator;$env:Path"
```

Если Android SDK установлен в другом каталоге, нужно заменить значение `ANDROID_HOME` на фактический путь. Последующие команды `adb`, `appium` и `mvn` выполняются в PowerShell без изменений.

### Настройка Android SDK в Linux

В терминале Linux переменные задаются так же, как в macOS, но обычно используется другой путь к SDK:

```bash
export ANDROID_HOME="$HOME/Android/Sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
```

При нестандартном расположении SDK нужно указать фактический путь. Для аппаратного ускорения эмулятора может потребоваться включённый KVM. Последующие команды `adb`, `appium` и `mvn` выполняются без изменений.

Проверить эмулятор и приложение:

```bash
adb devices
adb shell pm list packages org.wikipedia
```

В выводе первой команды эмулятор должен иметь состояние `device`, а вторая команда должна вывести `package:org.wikipedia`.

Если приложение ещё не установлено, скачать APK Wikipedia из официального источника и выполнить:

```bash
adb install "/полный/путь/к/wikipedia.apk"
```

Установить Appium Server и драйвер UiAutomator2 (один раз):

```bash
npm install -g appium
appium driver install uiautomator2
```

Проверить установленный драйвер:

```bash
appium driver list --installed
```

Перед мобильными тестами запустить Appium в отдельном терминале и не закрывать его до завершения прогона:

```bash
appium
```

По умолчанию тесты подключаются к `http://127.0.0.1:4723`.

## Запуск

Перейти в папку проекта:

```bash
cd "/полный/путь/к/проекту"
```

Запустить четыре веб-теста:

```bash
mvn clean test
```

Запустить три мобильных теста при запущенных эмуляторе и Appium:

```bash
mvn -DsuiteXmlFile=src/test/resources/testng-mobile.xml clean test
```

Для обычного запуска используется набор `src/test/resources/testng-web.xml`, указанный в `pom.xml`.

Пример успешного результата веб-набора:

```text
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Пример успешного результата мобильного набора:

```text
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Настройки

Основные параметры находятся в `src/test/resources/config.properties`:

- адрес сайта и браузер;
- тайм-ауты явных ожиданий и загрузки страниц;
- адрес Appium;
- имя Android-устройства;
- пакет и стартовая activity Wikipedia.

При необходимости значение можно передать через системное свойство Maven, например:

```bash
mvn -DsuiteXmlFile=src/test/resources/testng-mobile.xml -Dandroid.device.name="Medium Phone" test
```

## Отчёты

После запуска отчёты TestNG и Maven Surefire находятся в папке:

```text
target/surefire-reports/
```

Основные файлы: `TEST-TestSuite.xml`, `TestSuite.txt` и `testng-results.xml`. Каждый новый запуск с `clean` удаляет предыдущую папку `target`, поэтому, при необходимости, отчёты следует сохранить отдельно до следующего прогона.

Сообщение `SLF4J: Defaulting to no-operation (NOP) logger implementation` означает отсутствие настроенного логгера и не влияет на результат тестов.

## Структура проекта

```text
src/test/java/ru/master/automation/
├── config/          # чтение config.properties
├── pages/
│   ├── web/         # Page Object страниц Банка России
│   └── mobile/      # Page Object экранов Wikipedia
├── tests/
│   ├── web/         # базовый класс и веб-тесты
│   └── mobile/      # базовый класс и мобильные тесты
└── utils/           # создание WebDriver и AndroidDriver

src/test/resources/
├── config.properties
├── testng-web.xml
└── testng-mobile.xml
```

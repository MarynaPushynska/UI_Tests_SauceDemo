package com.uitests.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Driver {

    // закриваємо конструктор
    private Driver(){}

    // Thread-safe пул драйверів для паралельних тестів
    private static InheritableThreadLocal<WebDriver> driverPool = new InheritableThreadLocal<>();

    public static WebDriver getDriver(){

        if (driverPool.get() == null) {

            // читаємо тип браузера з configuration.properties
            // приклад: browser=chrome / firefox
            String browserType = ConfigurationReader.getProperty("browser");

            // опціональні прапорці з конфіга
            boolean incognito = "true".equalsIgnoreCase(ConfigurationReader.getProperty("incognito"));
            boolean headless  = "true".equalsIgnoreCase(ConfigurationReader.getProperty("headless"));

            // таймаут неявного очікування (за замовчуванням 10с)
            long implicitWaitSec;
            try {
                implicitWaitSec = Long.parseLong(ConfigurationReader.getProperty("implicitWait"));
            } catch (Exception e) {
                implicitWaitSec = 10;
            }

            switch (browserType.toLowerCase()) {

                case "chrome": {
                    ChromeOptions options = new ChromeOptions();

                    // вимикаємо Google Password Manager + автозбереження
                    Map<String, Object> prefs = new HashMap<>();
                    prefs.put("credentials_enable_service", false);
                    prefs.put("profile.password_manager_enabled", false);
                    options.setExperimentalOption("prefs", prefs);

                    // прибираємо онбординг/перевірку витоків паролів
                    options.addArguments("--disable-features=PasswordManagerOnboarding,PasswordLeakDetection");

                    if (incognito) options.addArguments("--incognito");
                    if (headless)  options.addArguments("--headless=new");

                    // Selenium Manager сам підтягне сумісний chromedriver
                    driverPool.set(new ChromeDriver(options));
                    break;
                }

                case "firefox": {
                    FirefoxOptions options = new FirefoxOptions();
                    // відключаємо збереження паролів у Firefox
                    options.addPreference("signon.rememberSignons", false);
                    options.addPreference("signon.autofillForms", false);
                    options.addPreference("extensions.formautofill.creditCards.enabled", false);

                    if (incognito) options.addArguments("-private");
                    if (headless)  options.addArguments("-headless");

                    driverPool.set(new FirefoxDriver(options));
                    break;
                }

                default:
                    throw new IllegalArgumentException("Unsupported browser type: " + browserType);
            }

            // загальні налаштування вікна і таймаутів
            driverPool.get().manage().window().maximize();
            driverPool.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitSec));
        }

        return driverPool.get();
    }

    public static void closeDriver(){
        if (driverPool.get() != null){
            driverPool.get().quit();
            driverPool.remove();
        }
    }
}
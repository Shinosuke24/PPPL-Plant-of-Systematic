package com.pad2lab.driver;

import com.pad2lab.support.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
  private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

  private DriverFactory() {
  }

  public static WebDriver createDriver() {
    WebDriver existing = DRIVER.get();
    if (existing != null) {
      return existing;
    }

    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--window-size=1440,1024");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--no-sandbox");

    // Allow explicit JVM property override
    String chromeBinary = System.getProperty("chromeBinary");
    if (chromeBinary != null && !chromeBinary.isBlank()) {
      options.setBinary(chromeBinary);
    } else {
      // Check common environment variables
      String envBin = System.getenv("CHROME_BIN");
      if (envBin == null || envBin.isBlank()) {
        envBin = System.getenv("CHROME_BINARY");
      }
      if (envBin != null && !envBin.isBlank() && Files.exists(Path.of(envBin))) {
        options.setBinary(envBin);
      } else {
        // Probe common macOS/Chromium locations
        String[] candidates = new String[] {
          "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome",
          "/Applications/Chromium.app/Contents/MacOS/Chromium",
          "/Applications/Google Chrome Canary.app/Contents/MacOS/Google Chrome Canary",
          "/Applications/Google Chrome Beta.app/Contents/MacOS/Google Chrome Beta",
          "/usr/bin/google-chrome",
          "/usr/bin/chromium",
          "/usr/bin/chromium-browser"
        };
        boolean found = false;
        for (String candidate : candidates) {
          Path p = Path.of(candidate);
          if (Files.exists(p)) {
            options.setBinary(candidate);
            found = true;
            break;
          }
        }
        if (!found) {
          throw new IllegalStateException(
              "Chrome/Chromium binary not found. Install Google Chrome or pass -DchromeBinary=/path/to/chrome or set CHROME_BIN env var.");
        }
      }
    }

    if (TestConfig.headless()) {
      options.addArguments("--headless=new");
    }

    ChromeDriver driver = new ChromeDriver(options);
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.timeoutSeconds()));
    driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(TestConfig.timeoutSeconds()));
    DRIVER.set(driver);
    return driver;
  }

  public static WebDriver getDriver() {
    WebDriver driver = DRIVER.get();
    if (driver == null) {
      return createDriver();
    }
    return driver;
  }

  public static void quitDriver() {
    WebDriver driver = DRIVER.get();
    if (driver != null) {
      driver.quit();
      DRIVER.remove();
    }
  }
}

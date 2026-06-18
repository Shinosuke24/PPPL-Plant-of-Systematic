package com.pad2lab.hooks;

import com.pad2lab.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CountDownLatch;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
  @Before
  public void beforeScenario() {
    DriverFactory.createDriver().manage().deleteAllCookies();
  }

  @After
  public void afterScenario(Scenario scenario) {
    WebDriver driver = DriverFactory.getDriver();
    if (scenario.isFailed() && driver != null) {
      try {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "failure-screenshot");

        Path outputDir = Paths.get("target", "screenshots");
        Files.createDirectories(outputDir);
        String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9._-]", "_");
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        Files.write(outputDir.resolve(timestamp + "-" + safeName + ".png"), screenshot);
      } catch (Exception exception) {
        System.err.println("Unable to save screenshot: " + exception.getMessage());
      }
    }
    // Optionally keep browser open for manual inspection during demos
    try {
      if (com.pad2lab.support.TestConfig.keepBrowserOpen()) {
        long secs = com.pad2lab.support.TestConfig.keepBrowserOpenSeconds();
        if (secs > 0) {
          System.out.println("keepBrowserOpen=true — keeping browser open for " + secs + " seconds for inspection...");
          Thread.sleep(secs * 1000);
          DriverFactory.quitDriver();
          return;
        } else {
          System.out.println("keepBrowserOpen=true & keepBrowserOpenSeconds=0 — keeping browser open until the process is stopped...");
          new CountDownLatch(1).await();
        }
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    DriverFactory.quitDriver();
  }
}

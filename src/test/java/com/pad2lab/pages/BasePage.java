package com.pad2lab.pages;

import com.pad2lab.support.TestConfig;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
  protected final WebDriver driver;
  protected final WebDriverWait wait;

  protected BasePage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.timeoutSeconds()));
  }

  protected void openPath(String path) {
    pauseForDemo();
    driver.get(TestConfig.baseUrl() + path);
  }

  protected WebElement visible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected void click(By locator) {
    pauseForDemo();
    visible(locator).click();
  }

  protected void type(By locator, String value) {
    pauseForDemo();
    WebElement element = visible(locator);
    element.clear();
    element.sendKeys(value);
  }

  protected boolean displayed(By locator) {
    try {
      return visible(locator).isDisplayed();
    } catch (RuntimeException exception) {
      return false;
    }
  }

  protected void pauseForDemo() {
    long delayMs = TestConfig.demoDelayMs();
    if (delayMs <= 0) {
      return;
    }

    try {
      Thread.sleep(delayMs);
    } catch (InterruptedException exception) {
      Thread.currentThread().interrupt();
    }
  }
}

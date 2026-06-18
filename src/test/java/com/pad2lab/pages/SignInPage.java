package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage extends BasePage {
  private static final By TITLE = By.cssSelector("h1");
  private static final By GOOGLE_BUTTON = By.xpath("//button[normalize-space()='Sign In with Google']");
  private static final By BACK_BUTTON = By.xpath("//button[normalize-space()='Back to Home']");

  public SignInPage(WebDriver driver) {
    super(driver);
  }

  public SignInPage open() {
    openPath("/signin");
    return this;
  }

  public SignInPage assertLoaded() {
    visible(GOOGLE_BUTTON);
    visible(BACK_BUTTON);
    return this;
  }
}

package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
  private static final By TITLE = By.xpath("//h1[contains(.,'Welcome back')]");
  private static final By SIGN_OUT_BUTTON = By.xpath("//button[normalize-space()='Sign Out']");

  public DashboardPage(WebDriver driver) {
    super(driver);
  }

  public DashboardPage open() {
    openPath("/dashboard");
    return this;
  }

  public DashboardPage assertLoaded() {
    visible(TITLE);
    visible(SIGN_OUT_BUTTON);
    return this;
  }

  public void signOut() {
    click(SIGN_OUT_BUTTON);
  }
}

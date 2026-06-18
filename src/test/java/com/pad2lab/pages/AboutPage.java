package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutPage extends BasePage {
  private static final By TITLE = By.xpath("//h2[normalize-space()='About Our Laboratory']");

  public AboutPage(WebDriver driver) {
    super(driver);
  }

  public AboutPage open() {
    openPath("/about");
    return this;
  }

  public AboutPage assertLoaded() {
    visible(TITLE);
    return this;
  }
}

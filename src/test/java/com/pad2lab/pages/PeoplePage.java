package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PeoplePage extends BasePage {
  private static final By TITLE = By.xpath("//h1[contains(.,'Team of laboratory of plant systematic')]");

  public PeoplePage(WebDriver driver) {
    super(driver);
  }

  public PeoplePage open() {
    openPath("/people");
    return this;
  }

  public PeoplePage assertLoaded() {
    visible(TITLE);
    return this;
  }
}

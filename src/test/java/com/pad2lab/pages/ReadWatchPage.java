package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReadWatchPage extends BasePage {
  private static final By TITLE = By.xpath("//h1[normalize-space()='Learning Resources']");
  private static final By ANNOUNCEMENTS = By.xpath("//h2[normalize-space()='Latest Announcements']");

  public ReadWatchPage(WebDriver driver) {
    super(driver);
  }

  public ReadWatchPage open() {
    openPath("/read-watch");
    return this;
  }

  public ReadWatchPage assertLoaded() {
    visible(TITLE);
    visible(ANNOUNCEMENTS);
    return this;
  }
}

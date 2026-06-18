package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
  private static final By HERO_TITLE = By.xpath("//h1[contains(.,'laboratory of plant systematic')]");
  private static final By ABOUT_LINK = By.xpath("//a[normalize-space()='About']");
  private static final By PEOPLE_LINK = By.cssSelector("a[href='/people']");
  private static final By READ_WATCH_LINK = By.xpath("//a[normalize-space()='Read and Watch']");
  private static final By SIGN_IN_LINK = By.cssSelector("a[href='/signin']");
  private static final By ENTER_PORTAL_BUTTON = By.xpath("//button[normalize-space()='Enter Portal']");
  private static final By STUDENT_PORTAL_HEADING = By.xpath("//h2[normalize-space()='Student Portal Menu']");
  private static final By RESEARCH_CARD = By.xpath("//a[@href='/portal/penelitian']");

  public HomePage(WebDriver driver) {
    super(driver);
  }

  public HomePage open() {
    openPath("/");
    return this;
  }

  public HomePage assertLoaded() {
    visible(HERO_TITLE);
    return this;
  }

  public void openAbout() {
    click(ABOUT_LINK);
  }

  public void openPeople() {
    // Some layouts hide the nav links; open the People page directly for stability
    openPath("/people");
  }

  public void openReadWatch() {
    click(READ_WATCH_LINK);
  }

  public void openSignIn() {
    openPath("/signin");
  }

  public void openResearchPortal() {
    click(ENTER_PORTAL_BUTTON);
    visible(STUDENT_PORTAL_HEADING);
    click(RESEARCH_CARD);
  }
}

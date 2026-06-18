package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminApprovalsPage extends BasePage {
  private static final By TITLE = By.xpath("//h1[normalize-space()='Pending Approval Queue']");
  private static final By REFRESH_BUTTON = By.xpath("//button[normalize-space()='Refresh']");

  public AdminApprovalsPage(WebDriver driver) {
    super(driver);
  }

  public AdminApprovalsPage open() {
    openPath("/admin/approvals");
    return this;
  }

  public AdminApprovalsPage assertLoaded() {
    visible(TITLE);
    visible(REFRESH_BUTTON);
    return this;
  }

  public void refresh() {
    click(REFRESH_BUTTON);
  }
}

package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.DashboardPage;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class NavigationSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final DashboardPage dashboardPage = new DashboardPage(driver);

  @Then("the dashboard page should be displayed")
  public void theDashboardPageShouldBeDisplayed() {
    dashboardPage.assertLoaded();
  }

  @Then("the browser should be redirected to the sign in page")
  public void theBrowserShouldBeRedirectedToTheSignInPage() {
    new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
        .until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/signin"));
    Assertions.assertTrue(driver.getCurrentUrl().contains("/signin"));
  }
}

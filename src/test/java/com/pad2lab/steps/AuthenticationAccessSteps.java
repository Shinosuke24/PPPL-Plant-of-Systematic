package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.AdminApprovalsPage;
import com.pad2lab.pages.DashboardPage;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;

public class AuthenticationAccessSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final DashboardPage dashboardPage = new DashboardPage(driver);
  private final AdminApprovalsPage adminApprovalsPage = new AdminApprovalsPage(driver);

  @Given("I open the dashboard page")
  public void iOpenTheDashboardPage() {
    dashboardPage.open();
  }

  @Given("I open the admin approvals page")
  public void iOpenTheAdminApprovalsPage() {
    adminApprovalsPage.open();
  }
}

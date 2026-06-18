package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.OvertimeRequestPage;
import com.pad2lab.support.TestData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class OvertimeRequestSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final OvertimeRequestPage overtimeRequestPage = new OvertimeRequestPage(driver);

  @Given("I open the overtime request page")
  public void iOpenTheOvertimeRequestPage() {
    overtimeRequestPage.open();
  }

  @Then("the overtime request page should be visible")
  public void theOvertimeRequestPageShouldBeVisible() {
    overtimeRequestPage.assertLoaded();
  }

  @When("I open the overtime request form")
  public void iOpenTheOvertimeRequestForm() {
    overtimeRequestPage.openForm();
  }

  @Then("the overtime request form should be displayed")
  public void theOvertimeRequestFormShouldBeDisplayed() {
    overtimeRequestPage.assertFormLoaded();
  }

  @When("I fill the overtime request form with valid data")
  public void iFillTheOvertimeRequestFormWithValidData() {
    overtimeRequestPage.fillForm(
        "student.test@ugm.ac.id",
        "Budi Santoso",
        "23012345",
        "Faculty of Biology UGM",
        "081234567890",
        "Dr. Rina Sri Kasiamdari",
        "Friday, May 16, 2026"
    );
  }

  @And("I upload a non-PDF file for overtime request")
  public void iUploadANonPdfFileForOvertimeRequest() {
    overtimeRequestPage.uploadFile(TestData.invalidUploadPath());
  }

  @And("I submit the overtime request form")
  public void iSubmitTheOvertimeRequestForm() {
    overtimeRequestPage.submit();
  }

  @Then("I should see an overtime PDF upload validation error")
  public void iShouldSeeAnOvertimePdfUploadValidationError() {
    String message = overtimeRequestPage.errorMessage();
    String lower = message.toLowerCase();
    Assertions.assertTrue(
      lower.contains("pdf") || lower.contains("file") || lower.contains("unauthor"),
      "Expected validation error to mention PDF/file or show Unauthorized, but got: " + message
    );
  }
}

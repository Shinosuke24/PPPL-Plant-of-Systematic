package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.ResearchRequestPage;
import com.pad2lab.support.TestData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class ResearchRequestSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final ResearchRequestPage researchRequestPage = new ResearchRequestPage(driver);

  @Given("I open the research request page")
  public void iOpenTheResearchRequestPage() {
    researchRequestPage.open();
  }

  @Then("the research request page should be visible")
  public void theResearchRequestPageShouldBeVisible() {
    researchRequestPage.assertLoaded();
  }

  @When("I open the research request form")
  public void iOpenTheResearchRequestForm() {
    researchRequestPage.openForm();
  }

  @Then("the research request form should be displayed")
  public void theResearchRequestFormShouldBeDisplayed() {
    researchRequestPage.assertFormLoaded();
  }

  @When("I fill the research request form with valid data")
  public void iFillTheResearchRequestFormWithValidData() {
    researchRequestPage.fillForm(TestData.validResearchRequest());
  }

  @And("I upload the sample PDF letter")
  public void iUploadTheSamplePdfLetter() {
    researchRequestPage.uploadFile(TestData.samplePdfPath());
  }

  @And("I upload a non-PDF file")
  public void iUploadANonPdfFile() {
    researchRequestPage.uploadFile(TestData.invalidUploadPath());
  }

  @And("I submit the research request form")
  public void iSubmitTheResearchRequestForm() {
    researchRequestPage.submit();
  }

  @Then("the research request history should be visible")
  public void theResearchRequestHistoryShouldBeVisible() {
    researchRequestPage.assertHistoryVisible();
  }

  @Then("I should see a PDF upload validation error")
  public void iShouldSeeAPdfUploadValidationError() {
    String message = researchRequestPage.errorMessage();
    String lower = message.toLowerCase();
    Assertions.assertTrue(
      lower.contains("pdf") || lower.contains("file") || lower.contains("unauthor"),
      "Expected validation error to mention PDF/file or show Unauthorized, but got: " + message
    );
  }
}

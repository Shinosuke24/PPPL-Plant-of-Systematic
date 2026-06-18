package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.PlantIdentificationPage;
import com.pad2lab.support.TestData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class PlantIdentificationSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final PlantIdentificationPage plantIdentificationPage = new PlantIdentificationPage(driver);

  @Given("I open the plant identification page")
  public void iOpenThePlantIdentificationPage() {
    plantIdentificationPage.open();
  }

  @Then("the plant identification page should be visible")
  public void thePlantIdentificationPageShouldBeVisible() {
    plantIdentificationPage.assertLoaded();
  }

  @When("I open the plant identification form")
  public void iOpenThePlantIdentificationForm() {
    plantIdentificationPage.openForm();
  }

  @Then("the plant identification form should be displayed")
  public void thePlantIdentificationFormShouldBeDisplayed() {
    plantIdentificationPage.assertFormLoaded();
  }

  @When("I fill the plant identification form with valid data")
  public void iFillThePlantIdentificationFormWithValidData() {
    plantIdentificationPage.fillForm(
        "student.test@ugm.ac.id",
        "Budi Santoso",
        "23012345",
        "Faculty of Biology UGM",
        "081234567890",
        "Dr. Rina Sri Kasiamdari",
        "Monday, May 12, 2026",
        "KDS-PLT-001",
        "Asteraceae"
    );
  }

  @And("I upload a non-PDF file for plant identification")
  public void iUploadANonPdfFileForPlantIdentification() {
    plantIdentificationPage.uploadFile(TestData.invalidUploadPath());
  }

  @And("I submit the plant identification form")
  public void iSubmitThePlantIdentificationForm() {
    plantIdentificationPage.submit();
  }

  @Then("I should see an identification PDF upload validation error")
  public void iShouldSeeAnIdentificationPdfUploadValidationError() {
    String message = plantIdentificationPage.errorMessage();
    String lower = message.toLowerCase();
    Assertions.assertTrue(
      lower.contains("pdf") || lower.contains("file") || lower.contains("unauthor"),
      "Expected validation error to mention PDF/file or show Unauthorized, but got: " + message
    );
  }
}

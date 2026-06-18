package com.pad2lab.steps;

import com.pad2lab.pages.AboutPage;
import com.pad2lab.pages.HomePage;
import com.pad2lab.pages.PeoplePage;
import com.pad2lab.pages.ReadWatchPage;
import com.pad2lab.pages.ResearchRequestPage;
import com.pad2lab.pages.SignInPage;
import com.pad2lab.driver.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class PublicFlowSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final HomePage homePage = new HomePage(driver);
  private final AboutPage aboutPage = new AboutPage(driver);
  private final PeoplePage peoplePage = new PeoplePage(driver);
  private final ReadWatchPage readWatchPage = new ReadWatchPage(driver);
  private final SignInPage signInPage = new SignInPage(driver);
  private final ResearchRequestPage researchRequestPage = new ResearchRequestPage(driver);

  @Given("I open the home page")
  public void iOpenTheHomePage() {
    homePage.open();
  }

  @Then("the home page should be displayed")
  public void theHomePageShouldBeDisplayed() {
    homePage.assertLoaded();
  }

  @When("I open the about page")
  public void iOpenTheAboutPage() {
    homePage.openAbout();
  }

  @Then("the about page should be displayed")
  public void theAboutPageShouldBeDisplayed() {
    aboutPage.assertLoaded();
  }

  @When("I open the people page")
  public void iOpenThePeoplePage() {
    homePage.openPeople();
  }

  @Then("the people page should be displayed")
  public void thePeoplePageShouldBeDisplayed() {
    peoplePage.assertLoaded();
  }

  @When("I open the read and watch page")
  public void iOpenTheReadAndWatchPage() {
    homePage.openReadWatch();
  }

  @Then("the read and watch page should be displayed")
  public void theReadAndWatchPageShouldBeDisplayed() {
    readWatchPage.assertLoaded();
  }

  @When("I open the sign in page")
  public void iOpenTheSignInPage() {
    homePage.openSignIn();
  }

  @Then("the sign in page should be displayed")
  public void theSignInPageShouldBeDisplayed() {
    signInPage.assertLoaded();
  }

  @When("I open the research portal from the student portal menu")
  public void iOpenTheResearchPortalFromTheStudentPortalMenu() {
    homePage.openResearchPortal();
  }

  @Then("the research request page should be displayed")
  public void theResearchRequestPageShouldBeDisplayed() {
    researchRequestPage.assertLoaded();
  }
}

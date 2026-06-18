package com.pad2lab.pages;

import com.pad2lab.support.ResearchRequestData;
import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResearchRequestPage extends BasePage {
  private static final By TITLE = By.xpath("//h1[normalize-space()='Research Request']");
  private static final By NEW_FORM_BUTTON = By.xpath("//button[normalize-space()='New Form']");
  private static final By FORM_TITLE = By.xpath("//*[contains(normalize-space(.),'Research Request Form')]");
  private static final By EMAIL_INPUT = By.cssSelector("input[placeholder='name@example.com']");
  private static final By FULL_NAME_INPUT = By.cssSelector("input[placeholder='Full name']");
  private static final By NIM_INPUT = By.cssSelector("input[placeholder='Student ID number']");
  private static final By INSTITUTION_INPUT = By.cssSelector("input[placeholder='Example: UGM, Faculty of Biology']");
  private static final By WA_INPUT = By.cssSelector("input[placeholder='08xxxxxxxxxx']");
  private static final By SUPERVISOR_INPUT = By.cssSelector("input[placeholder='Supervisor name']");
  private static final By SCHEDULE_TEXTAREA = By.cssSelector("textarea[placeholder='Write the planned research day and date']");
  private static final By FILE_INPUT = By.cssSelector("input[type='file']");
  private static final By SUBMIT_BUTTON = By.xpath("//button[normalize-space()='Submit Request']");
  private static final By HISTORY_TITLE = By.xpath("//h2[normalize-space()='Research Request History']");
  private static final By ERROR_BOX = By.xpath("//div[contains(@class,'text-red-700') or contains(@class,'bg-red-50')]");

  public ResearchRequestPage(WebDriver driver) {
    super(driver);
  }

  public ResearchRequestPage open() {
    openPath("/portal/penelitian");
    return this;
  }

  public ResearchRequestPage assertLoaded() {
    visible(TITLE);
    visible(NEW_FORM_BUTTON);
    visible(HISTORY_TITLE);
    return this;
  }

  public ResearchRequestPage openForm() {
    click(NEW_FORM_BUTTON);
    visible(FORM_TITLE);
    return this;
  }

  public ResearchRequestPage assertFormLoaded() {
    visible(FORM_TITLE);
    return this;
  }

  public ResearchRequestPage fillForm(ResearchRequestData data) {
    type(EMAIL_INPUT, data.email());
    type(FULL_NAME_INPUT, data.fullName());
    type(NIM_INPUT, data.nim());
    type(INSTITUTION_INPUT, data.institutionName());
    type(WA_INPUT, data.whatsappNumber());
    type(SUPERVISOR_INPUT, data.supervisorName());
    type(SCHEDULE_TEXTAREA, data.schedule());
    return this;
  }

  public ResearchRequestPage uploadFile(Path filePath) {
    visible(FILE_INPUT).sendKeys(filePath.toAbsolutePath().toString());
    return this;
  }

  public ResearchRequestPage submit() {
    click(SUBMIT_BUTTON);
    return this;
  }

  public ResearchRequestPage assertHistoryVisible() {
    visible(HISTORY_TITLE);
    return this;
  }

  public String errorMessage() {
    return visible(ERROR_BOX).getText();
  }
}

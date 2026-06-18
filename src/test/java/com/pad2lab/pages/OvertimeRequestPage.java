package com.pad2lab.pages;

import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OvertimeRequestPage extends BasePage {
  private static final By TITLE = By.xpath("//h1[normalize-space()='Overtime Request Form']");
  private static final By NEW_FORM_BUTTON = By.xpath("//button[normalize-space()='New Form']");
  private static final By FORM_TITLE = By.xpath("//*[contains(normalize-space(.),'Overtime Request Form')]");
  
  private static final By EMAIL_INPUT = By.cssSelector("input[placeholder='name@example.com']");
  private static final By FULL_NAME_INPUT = By.cssSelector("input[placeholder='Full name']");
  private static final By NIM_INPUT = By.cssSelector("input[placeholder='Student ID number']");
  private static final By INSTITUTION_INPUT = By.cssSelector("input[placeholder='Example: UGM, Faculty of Biology']");
  private static final By WA_INPUT = By.cssSelector("input[placeholder='08xxxxxxxxxx']");
  private static final By SUPERVISOR_INPUT = By.cssSelector("input[placeholder='Supervisor name']");
  private static final By SCHEDULE_TEXTAREA = By.cssSelector("textarea[placeholder='Example: Friday, May 16, 2026']");
  private static final By FILE_INPUT = By.cssSelector("input[type='file']");
  
  private static final By SUBMIT_BUTTON = By.xpath("//button[normalize-space()='Submit']");
  private static final By HISTORY_TITLE = By.xpath("//h2[normalize-space()='Overtime Submission History']");
  private static final By ERROR_BOX = By.xpath("//div[contains(@class,'text-red-700') or contains(@class,'bg-red-50')]");

  public OvertimeRequestPage(WebDriver driver) {
    super(driver);
  }

  public OvertimeRequestPage open() {
    openPath("/portal/kerja-lembur");
    return this;
  }

  public OvertimeRequestPage assertLoaded() {
    visible(TITLE);
    visible(NEW_FORM_BUTTON);
    visible(HISTORY_TITLE);
    return this;
  }

  public OvertimeRequestPage openForm() {
    click(NEW_FORM_BUTTON);
    visible(FORM_TITLE);
    return this;
  }

  public OvertimeRequestPage assertFormLoaded() {
    visible(FORM_TITLE);
    return this;
  }

  public OvertimeRequestPage fillForm(
      String email,
      String nama,
      String nim,
      String namaInstitusi,
      String noWa,
      String namaDosenPembimbing,
      String jadwalLembur) {
    type(EMAIL_INPUT, email);
    type(FULL_NAME_INPUT, nama);
    type(NIM_INPUT, nim);
    type(INSTITUTION_INPUT, namaInstitusi);
    type(WA_INPUT, noWa);
    type(SUPERVISOR_INPUT, namaDosenPembimbing);
    type(SCHEDULE_TEXTAREA, jadwalLembur);
    return this;
  }

  public OvertimeRequestPage uploadFile(Path filePath) {
    visible(FILE_INPUT).sendKeys(filePath.toAbsolutePath().toString());
    return this;
  }

  public OvertimeRequestPage submit() {
    click(SUBMIT_BUTTON);
    return this;
  }

  public String errorMessage() {
    return visible(ERROR_BOX).getText();
  }
}

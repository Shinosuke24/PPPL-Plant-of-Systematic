package com.pad2lab.pages;

import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PlantIdentificationPage extends BasePage {
  private static final By TITLE = By.xpath("//h1[normalize-space()='Plant Identification Form']");
  private static final By NEW_FORM_BUTTON = By.xpath("//button[normalize-space()='New Form']");
  private static final By FORM_TITLE = By.xpath("//*[contains(normalize-space(.),'Plant Identification Request Form')]");
  
  private static final By EMAIL_INPUT = By.cssSelector("input[placeholder='name@example.com']");
  private static final By FULL_NAME_INPUT = By.cssSelector("input[placeholder='Full name']");
  private static final By NIM_INPUT = By.cssSelector("input[placeholder='Student ID number']");
  private static final By INSTITUTION_INPUT = By.cssSelector("input[placeholder='Example: UGM, Faculty of Biology']");
  private static final By WA_INPUT = By.cssSelector("input[placeholder='08xxxxxxxxxx']");
  private static final By SUPERVISOR_INPUT = By.cssSelector("input[placeholder='Supervisor name']");
  private static final By SCHEDULE_TEXTAREA = By.cssSelector("textarea[placeholder='Example: Monday, May 12, 2026']");
  private static final By FILE_INPUT = By.cssSelector("input[type='file']");
  
  private static final By CODE_NAME_INPUT = By.cssSelector("input[placeholder='Example: KDS-PLT-001']");
  private static final By FAMILY_INPUT = By.cssSelector("input[placeholder='Example: Asteraceae']");
  
  private static final By SUBMIT_BUTTON = By.xpath("//button[normalize-space()='Submit']");
  private static final By HISTORY_TITLE = By.xpath("//h2[normalize-space()='Identification Submission History']");
  private static final By ERROR_BOX = By.xpath("//div[contains(@class,'text-red-700') or contains(@class,'bg-red-50')]");

  public PlantIdentificationPage(WebDriver driver) {
    super(driver);
  }

  public PlantIdentificationPage open() {
    openPath("/portal/identifikasi");
    return this;
  }

  public PlantIdentificationPage assertLoaded() {
    visible(TITLE);
    visible(NEW_FORM_BUTTON);
    visible(HISTORY_TITLE);
    return this;
  }

  public PlantIdentificationPage openForm() {
    click(NEW_FORM_BUTTON);
    visible(FORM_TITLE);
    return this;
  }

  public PlantIdentificationPage assertFormLoaded() {
    visible(FORM_TITLE);
    return this;
  }

  public PlantIdentificationPage fillForm(
      String email,
      String nama,
      String nim,
      String namaInstitusi,
      String noWa,
      String namaDosenPembimbing,
      String jadwalPelaksanaan,
      String namaKode,
      String familyKelompok) {
    type(EMAIL_INPUT, email);
    type(FULL_NAME_INPUT, nama);
    type(NIM_INPUT, nim);
    type(INSTITUTION_INPUT, namaInstitusi);
    type(WA_INPUT, noWa);
    type(SUPERVISOR_INPUT, namaDosenPembimbing);
    type(SCHEDULE_TEXTAREA, jadwalPelaksanaan);
    type(CODE_NAME_INPUT, namaKode);
    type(FAMILY_INPUT, familyKelompok);
    return this;
  }

  public PlantIdentificationPage uploadFile(Path filePath) {
    visible(FILE_INPUT).sendKeys(filePath.toAbsolutePath().toString());
    return this;
  }

  public PlantIdentificationPage submit() {
    click(SUBMIT_BUTTON);
    return this;
  }

  public String errorMessage() {
    return visible(ERROR_BOX).getText();
  }
}

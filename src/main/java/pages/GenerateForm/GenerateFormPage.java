package pages.GenerateForm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.base.BasePage;

public class GenerateFormPage extends BasePage {

    @FindBy(id = "homepage-icon")
    private WebElement iconHomepage;

    @FindBy(id = "homepage-content")
    private WebElement contentHomepage;

    @FindBy(id = "generate-content-menu")
    private WebElement menuGenerateContent;

    @FindBy(id = "new-submission")
    private WebElement buttonNewSubmission;

    @FindBy(id = "form-name")
    private WebElement fieldFormName;

    @FindBy(id = "add-field")
    private WebElement buttonAddField;

    @FindBy(id = "field-name")
    private WebElement fieldName;

    @FindBy(id = "field-type")
    private WebElement fieldType;

    @FindBy(id = "type-input-select")
    private WebElement typeInputSelect;

    @FindBy(id = "option-list1")
    private WebElement optionList1;

    @FindBy(id = "option-list2")
    private WebElement optionList2;

    @FindBy(id = "type-image-picker")
    private WebElement typeImagePicker;

    @FindBy(id = "radio_mandatory")
    private WebElement radioMandatory;

    @FindBy(id = "radio_optional")
    private WebElement radioOptional;

    @FindBy(id = "button-generate-form")
    private WebElement buttonGenerate;

    @FindBy(id = "button-generate-form")
    private WebElement buttonOkPopUpSuccess;

    @FindBy(xpath = "//div[@id='form-name'][1]")
    private WebElement listSubmissionFormName1;


    public GenerateFormPage(WebDriver driver) {
        super(driver);
    }

    public void verifyUserInHomepage(){
        waitForElementVisible(iconHomepage);
        waitForElementVisible(contentHomepage);
    }

    public void clickMenuGenerateForm(){
        waitForElementVisible(menuGenerateContent);
        click(menuGenerateContent);
    }

    public void clickButtonNewSubmission(){
        waitForElementVisible(buttonNewSubmission);
        click(buttonNewSubmission);
    }

    public void clickButtonAddField(){
        waitForElementVisible(buttonAddField);
        click(buttonAddField);
    }

    public void inputFormName(String text){
        waitForElementVisible(fieldFormName);
        fieldFormName.sendKeys(text);
    }

    public void inputFieldName(String text){
        waitForElementVisible(fieldName);
        fieldName.sendKeys(text);
    }

    public void chooseSelectType(){
        waitForElementVisible(fieldType);
        click(fieldType);
        waitForElementVisible(typeInputSelect);
        click(typeInputSelect);
    }

    public void inputOptionList1(String text){
        waitForElementVisible(optionList1);
        optionList1.sendKeys(text);
    }
    public void inputOptionList2(String text){
        waitForElementVisible(optionList2);
        optionList2.sendKeys(text);
    }

    public void chooseAttachEvidence(){
        waitForElementVisible(fieldType);
        click(fieldType);
        waitForElementVisible(typeImagePicker);
        click(typeImagePicker);
    }

    public void clickRadioMandatory(){
        waitForElementVisible(radioMandatory);
        click(radioMandatory);
    }

    public void clickRadioOptional(){
        waitForElementVisible(radioOptional);
        click(radioOptional);
    }

    public void clickButtonGenerate(){
        waitForElementVisible(buttonGenerate);
        click(buttonGenerate);
    }

    public void verifyButtonOKPopUp(){
        waitForElementVisible(buttonOkPopUpSuccess);
        click(buttonOkPopUpSuccess);
    }

    public String getFormName1(){
        waitForElementVisible(listSubmissionFormName1);
        return listSubmissionFormName1.getText();
    }
}

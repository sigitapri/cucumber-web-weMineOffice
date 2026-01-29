package step_definitions.generateForm;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.GenerateForm.GenerateFormPage;
import java.io.IOException;

public class GenerateFormStep {

    WebDriver driver;
    public GenerateFormStep() throws IOException {
        super();
        this.driver= Hooks.driver;
    }

    @Given("user user on homepage")
    public void userUserOnHomepage() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.verifyUserInHomepage();
    }

    @And("user open menu generate from")
    public void userOpenMenuGenerateFrom() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickMenuGenerateForm();
    }

    @And("the user clicks button new submission")
    public void theUserClicksButtonNewSubmission() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickButtonNewSubmission();
    }

    @And("user input form name")
    public void userInputFormName() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.inputFormName("Equipment Inspection");
    }

    @And("user put field head safety as input select")
    public void userPutFieldHeadSafetyAsInputSelect() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickButtonAddField();
        generateFormPage.inputFieldName("Head Safety");
        generateFormPage.chooseSelectType();
    }

    @And("user input option list type of head safety")
    public void userInputOptionListTypeOfHeadSafety() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.inputOptionList1("Helmet Type A");
        generateFormPage.inputOptionList2("Helmet Type B");
    }

    @And("user put field head safety evidence as image picker")
    public void userPutFieldHeadSafetyEvidenceAsImagePicker() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.chooseAttachEvidence();
    }

    @And("user set field head safety mandatory")
    public void userSetFieldHeadSafetyMandatory() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickRadioMandatory();
    }

    @And("user put field eye safety as input select")
    public void userPutFieldEyeSafetyAsInputSelect() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickButtonAddField();
        generateFormPage.inputFieldName("Eye Safety");
        generateFormPage.chooseSelectType();
    }

    @And("user input  option list type of eye safety")
    public void userInputOptionListTypeOfEyeSafety() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.inputOptionList1("Google");
        generateFormPage.inputOptionList2("Safety Glass");
    }

    @And("user put field eye safety evidence as image picker")
    public void userPutFieldEyeSafetyEvidenceAsImagePicker() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.chooseAttachEvidence();
    }

    @And("user set field eye safety mandatory")
    public void userSetFieldEyeSafetyMandatory() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickRadioMandatory();
    }

    @And("user put field body safety as input select")
    public void userPutFieldBodySafetyAsInputSelect() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickButtonAddField();
        generateFormPage.inputFieldName("Body Safety");
        generateFormPage.chooseSelectType();
    }

    @And("user input  option list type of body safety")
    public void userInputOptionListTypeOfBodySafety() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.inputOptionList1("Jacket");
        generateFormPage.inputOptionList2("Vest");
    }

    @And("user put field body safety evidence as image picker")
    public void userPutFieldBodySafetyEvidenceAsImagePicker() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.chooseAttachEvidence();
    }

    @And("user set field body safety mandatory")
    public void userSetFieldBodySafetyMandatory() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickRadioMandatory();
    }

    @And("user put field foot safety as input select")
    public void userPutFieldFootSafetyAsInputSelect() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickButtonAddField();
        generateFormPage.inputFieldName("Foot Safety");
        generateFormPage.chooseSelectType();
    }

    @And("user input  option list type of foot safety")
    public void userInputOptionListTypeOfFootSafety() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.inputOptionList1("Low Cut Boots");
        generateFormPage.inputOptionList2("Mid Cut Boots");
    }

    @And("user put field foot safety evidence as image picker")
    public void userPutFieldFootSafetyEvidenceAsImagePicker() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.chooseAttachEvidence();
    }

    @And("user set field foot safety mandatory")
    public void userSetFieldFootSafetyMandatory() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickRadioMandatory();
    }

    @And("user click button generate form")
    public void userClickButtonGenerateForm() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.clickButtonGenerate();
    }

    @Then("verify new submission generated")
    public void verifyNewSubmissionGenerated() {
        GenerateFormPage generateFormPage = new GenerateFormPage(driver);
        generateFormPage.verifyButtonOKPopUp();
        Assert.assertEquals(generateFormPage.getFormName1(), "Equipment Inspection");
    }


}

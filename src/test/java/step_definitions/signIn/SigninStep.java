package step_definitions.signIn;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import pages.Signin.SigninPage;
import java.io.IOException;

public class SigninStep {

    WebDriver driver;
    public SigninStep() throws IOException {
        super();
        this.driver= Hooks.driver;
    }

    @Given("the user opens the WeMineOffice")
    public void theUserOpensTheWeMineOffice() {
        SigninPage signinPage = new SigninPage(driver);

    }

    @And("user input a registered username {string}")
    public void userInputARegisteredUsername(String text) {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.inputUsername(text);
        signinPage.clickButtonNext();
    }

    @And("verify redirect to microsoft login")
    public void verifyRedirectToMicrosoftLogin() {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.verifyLogoMicrosfot();
    }

    @And("user logs in with valid microsoft password {string}")
    public void userLogsInWithValidMicrosoftPassword(String text) {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.inputPassword(text);
        signinPage.clickButtonLogin();
    }

    @Then("verify login success")
    public void verifyLoginSuccess() {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.verifyIconProfileDisplayed();
    }

    @And("user input unregistered username {string}")
    public void userInputUnregisteredUsername(String text) {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.inputUsername(text);
    }

    @Then("verify display an error message username")
    public void verifyDisplayAnErrorMessageUsername() {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.verifyErrorMessageUsernameDisplayed();
    }

    @And("user logs in with invalid microsoft password {string}")
    public void userLogsInWithInvalidMicrosoftPassword(String text) {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.inputPassword(text);
    }

    @Then("verify display an error message password")
    public void verifyDisplayAnErrorMessagePassword() {
        SigninPage signinPage = new SigninPage(driver);
        signinPage.verifyWrongPasswordDisplayed();
    }
}

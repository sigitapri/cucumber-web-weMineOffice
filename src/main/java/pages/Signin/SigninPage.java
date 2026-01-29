package pages.Signin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.base.BasePage;

public class SigninPage extends BasePage {

    @FindBy(id = "username")
    private WebElement fieldUsername;

    @FindBy(id = "password")
    private WebElement fieldPassword;

    @FindBy(id = "next")
    private WebElement buttonNext;

    @FindBy(id = "loginButton")
    private WebElement buttonLogin;

    @FindBy(id = "ms-logo")
    private WebElement microsoftLogo;

    @FindBy(id = "profile-icon")
    private WebElement iconProfile;

    @FindBy(id = "error-usernameNotFound")
    private WebElement errorMessageUsernameNotfound;

    @FindBy(id = "error-wrongPassword")
    private WebElement errorMessageWrongPassword;


    public SigninPage(WebDriver driver) {
        super(driver);
    }

    public void inputUsername(String text){
        waitForElementVisible(fieldUsername);
        fieldUsername.sendKeys(text);
    }

    public void inputPassword(String text){
        waitForElementVisible(fieldPassword);
        fieldPassword.sendKeys(text);
    }

    public void clickButtonNext(){
        waitForElementVisible(buttonNext);
        click(buttonNext);
    }

    public void clickButtonLogin(){
        waitForElementVisible(buttonLogin);
        click(buttonLogin);
    }

    public void verifyLogoMicrosfot(){
        waitForElementVisible(microsoftLogo);
    }

    public void verifyIconProfileDisplayed(){
        waitForElementVisible(iconProfile);
    }

    public void verifyErrorMessageUsernameDisplayed(){
        waitForElementVisible(errorMessageUsernameNotfound);
    }

    public void verifyWrongPasswordDisplayed(){
        waitForElementVisible(errorMessageWrongPassword);
    }
}

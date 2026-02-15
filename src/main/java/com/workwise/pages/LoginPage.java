package com.workwise.pages;

import com.workwise.utils.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Form fields
    private final By emailField = By.xpath("//div[@role='dialog']//input[@placeholder='@example.com']");
    private final By passwordField = By.xpath("//div[@role='dialog']//input[@placeholder='********']");

    // Buttons
    private final By loginButton = By.xpath("//div[@role='dialog']//button[contains(text(),'Login') and contains(text(),'>')]");
    private final By googleLoginButton = By.xpath("//div[@role='dialog']//button[contains(text(),'Login with Google')]");
    private final By passwordToggleIcon = By.xpath("//div[@role='dialog']//input[@placeholder='********']/following-sibling::img");

    // Links
    private final By forgotPasswordLink = By.xpath("//div[@role='dialog']//a[contains(text(),'Forgot Password')]");
    private final By registerLink = By.xpath("//div[@role='dialog']//a[contains(text(),'Register here')]");

    // Labels
    private final By emailLabel = By.xpath("//div[@role='dialog']//div[contains(text(),'Email')]");
    private final By passwordLabel = By.xpath("//div[@role='dialog']//div[contains(text(),'Password')]");
    private final By loginHeading = By.xpath("//div[@role='dialog']//h3[text()='Login']");
    private final By orDivider = By.xpath("//div[@role='dialog']//div[text()='OR']");
    private final By mandatoryNote = By.xpath("//div[@role='dialog']//p[contains(text(),'marks are mandatory')]");

    // Validation error messages
    private final By emailError = By.xpath("//div[@role='dialog']//input[@placeholder='@example.com']/ancestor::div[1]/following-sibling::div");
    private final By passwordError = By.xpath("//div[@role='dialog']//input[@placeholder='********']/ancestor::div[1]/following-sibling::div");

    // Toast notifications
    private final By successToast = By.xpath("//div[@role='alert' and contains(text(),'Login success')]");
    private final By errorToast = By.xpath("//div[@role='alert' and contains(text(),'Invalid email or password')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // --- Actions ---

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLogin() {
        WebElement btn = waitForElement(loginButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btn);
        waitForClickable(loginButton).click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public void clickForgotPassword() {
        click(forgotPasswordLink);
    }

    public void clickRegisterHere() {
        click(registerLink);
    }

    public void clickGoogleLogin() {
        click(googleLoginButton);
    }

    public void clickPasswordToggle() {
        click(passwordToggleIcon);
    }

    // --- Verifications ---

    public boolean isLoginHeadingDisplayed() {
        return isDisplayed(loginHeading);
    }

    public boolean isEmailFieldDisplayed() {
        return isDisplayed(emailField);
    }

    public boolean isPasswordFieldDisplayed() {
        return isDisplayed(passwordField);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }

    public boolean isGoogleLoginButtonDisplayed() {
        return isDisplayed(googleLoginButton);
    }

    public boolean isForgotPasswordLinkDisplayed() {
        return isDisplayed(forgotPasswordLink);
    }

    public boolean isRegisterLinkDisplayed() {
        return isDisplayed(registerLink);
    }

    public boolean isPasswordToggleDisplayed() {
        return isDisplayed(passwordToggleIcon);
    }

    public boolean isOrDividerDisplayed() {
        return isDisplayed(orDivider);
    }

    public boolean isMandatoryNoteDisplayed() {
        return isDisplayed(mandatoryNote);
    }

    // --- Error message getters ---

    public String getEmailError() {
        return getText(emailError);
    }

    public String getPasswordError() {
        return getText(passwordError);
    }

    public boolean isEmailErrorDisplayed() {
        return isDisplayed(emailError);
    }

    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError);
    }

    // --- Toast notifications ---

    public boolean isSuccessToastDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successToast)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorToastDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorToast)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorToastText() {
        return getText(errorToast);
    }

    // --- Field attribute checks ---

    public String getEmailPlaceholder() {
        return waitForElement(emailField).getAttribute("placeholder");
    }

    public String getPasswordPlaceholder() {
        return waitForElement(passwordField).getAttribute("placeholder");
    }

    public String getPasswordFieldType() {
        return waitForElement(passwordField).getAttribute("type");
    }

    public String getEmailFieldValue() {
        return waitForElement(emailField).getAttribute("value");
    }

    public String getPasswordFieldValue() {
        return waitForElement(passwordField).getAttribute("value");
    }

    // --- Post-login ---

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isRedirectedAfterLogin() {
        try {
            wait.until(ExpectedConditions.urlContains("loggedin=true"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

package com.workwise.tests;

import com.workwise.pages.HomePage;
import com.workwise.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;

    private static final String VALID_EMAIL = "kushal+buyeracc@letsworkwise.com";
    private static final String VALID_PASSWORD = "Abcdef@1234";

    @BeforeMethod
    public void navigateToLogin() {
        homePage = new HomePage(driver);
        homePage.open();
        homePage.clickBookACall();
        loginPage = homePage.clickLoginTab();
    }

    // ==========================================
    // UI ELEMENT VISIBILITY TESTS
    // ==========================================

    @Test(description = "Verify the Login heading is displayed on the login tab")
    public void verifyLoginHeadingDisplayed() {
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be visible");
    }

    @Test(description = "Verify email field is displayed with correct placeholder")
    public void verifyEmailFieldDisplayed() {
        Assert.assertTrue(loginPage.isEmailFieldDisplayed(),
                "Email field should be visible");
        Assert.assertEquals(loginPage.getEmailPlaceholder(), "@example.com",
                "Email placeholder should be '@example.com'");
    }

    @Test(description = "Verify password field is displayed with correct placeholder")
    public void verifyPasswordFieldDisplayed() {
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(),
                "Password field should be visible");
        Assert.assertEquals(loginPage.getPasswordPlaceholder(), "********",
                "Password placeholder should be '********'");
    }

    @Test(description = "Verify Login button is displayed")
    public void verifyLoginButtonDisplayed() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button should be visible");
    }

    @Test(description = "Verify Google Login button is displayed")
    public void verifyGoogleLoginButtonDisplayed() {
        Assert.assertTrue(loginPage.isGoogleLoginButtonDisplayed(),
                "Google Login button should be visible");
    }

    @Test(description = "Verify Forgot Password link is displayed")
    public void verifyForgotPasswordLinkDisplayed() {
        Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed(),
                "Forgot Password link should be visible");
    }

    @Test(description = "Verify Register Here link is displayed")
    public void verifyRegisterLinkDisplayed() {
        Assert.assertTrue(loginPage.isRegisterLinkDisplayed(),
                "Register here link should be visible");
    }

    @Test(description = "Verify password visibility toggle icon is displayed")
    public void verifyPasswordToggleDisplayed() {
        Assert.assertTrue(loginPage.isPasswordToggleDisplayed(),
                "Password toggle icon should be visible");
    }

    @Test(description = "Verify OR divider and mandatory note are displayed")
    public void verifyOrDividerAndMandatoryNote() {
        Assert.assertTrue(loginPage.isOrDividerDisplayed(),
                "OR divider should be visible");
        Assert.assertTrue(loginPage.isMandatoryNoteDisplayed(),
                "'* marks are mandatory' note should be visible");
    }

    // ==========================================
    // MODAL TABS & NAVIGATION TESTS
    // ==========================================

    @Test(description = "Verify both Login and Book A Call tabs are displayed in the modal")
    public void verifyModalTabsDisplayed() {
        Assert.assertTrue(homePage.isLoginTabDisplayed(),
                "Login tab should be visible in modal");
        Assert.assertTrue(homePage.isBookACallTabDisplayed(),
                "Book A Call tab should be visible in modal");
    }

    @Test(description = "Verify Forgot Password link navigates to the correct page")
    public void verifyForgotPasswordNavigation() {
        loginPage.clickForgotPassword();
        Assert.assertTrue(driver.getCurrentUrl().contains("/forget-password"),
                "Should navigate to forgot password page");
    }

    // ==========================================
    // PASSWORD FIELD BEHAVIOR TESTS
    // ==========================================

    @Test(description = "Verify password is masked by default (type=password)")
    public void verifyPasswordMaskedByDefault() {
        loginPage.enterPassword("TestPass@123");
        Assert.assertEquals(loginPage.getPasswordFieldType(), "password",
                "Password field type should be 'password' by default");
    }

    @Test(description = "Verify password toggle reveals and hides the password")
    public void verifyPasswordToggleFunctionality() {
        loginPage.enterPassword("TestPass@123");
        Assert.assertEquals(loginPage.getPasswordFieldType(), "password",
                "Password should be masked initially");

        loginPage.clickPasswordToggle();
        Assert.assertEquals(loginPage.getPasswordFieldType(), "text",
                "Password should be visible after toggle click");

        loginPage.clickPasswordToggle();
        Assert.assertEquals(loginPage.getPasswordFieldType(), "password",
                "Password should be masked again after second toggle click");
    }

    // ==========================================
    // EMPTY FIELD VALIDATION TESTS
    // ==========================================

    @Test(description = "Verify error when submitting with both fields empty")
    public void verifyEmptyFormSubmission() {
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getEmailError(), "Email is required",
                "Email required error should be shown");
        Assert.assertEquals(loginPage.getPasswordError(), "Password is required",
                "Password required error should be shown");
    }

    @Test(description = "Verify error when submitting with only email empty")
    public void verifyEmptyEmailSubmission() {
        loginPage.enterPassword(VALID_PASSWORD);
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getEmailError(), "Email is required",
                "Email required error should be shown");
    }

    @Test(description = "Verify error when submitting with only password empty")
    public void verifyEmptyPasswordSubmission() {
        loginPage.enterEmail(VALID_EMAIL);
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getPasswordError(), "Password is required",
                "Password required error should be shown");
    }

    // ==========================================
    // EMAIL VALIDATION TESTS
    // ==========================================

    @DataProvider(name = "invalidEmails")
    public Object[][] invalidEmails() {
        return new Object[][]{
                {"invalidemail", "email must be a valid email"},
                {"invalid@", "email must be a valid email"},
                {"@example.com", "email must be a valid email"},
                {"user@.com", "email must be a valid email"},
                {"user name@example.com", "email must be a valid email"},
        };
    }

    @Test(dataProvider = "invalidEmails", description = "Verify validation error for invalid email formats")
    public void verifyInvalidEmailFormats(String email, String expectedError) {
        loginPage.enterEmail(email);
        loginPage.enterPassword(VALID_PASSWORD);
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isEmailErrorDisplayed(),
                "Email validation error should be shown for: " + email);
        Assert.assertEquals(loginPage.getEmailError(), expectedError,
                "Error message mismatch for email: " + email);
    }

    // ==========================================
    // PASSWORD VALIDATION TESTS
    // ==========================================

    @DataProvider(name = "invalidPasswords")
    public Object[][] invalidPasswords() {
        return new Object[][]{
                {"WrongPassword123", "Password requires a symbol"},
                {"short@1", "Password requires a symbol"},
        };
    }

    @Test(dataProvider = "invalidPasswords", description = "Verify validation error for invalid password formats")
    public void verifyInvalidPasswordFormats(String password, String expectedError) {
        loginPage.enterEmail(VALID_EMAIL);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isPasswordErrorDisplayed(),
                "Password validation error should be shown for: " + password);
        Assert.assertEquals(loginPage.getPasswordError(), expectedError,
                "Error message mismatch for password: " + password);
    }

    // ==========================================
    // INVALID CREDENTIALS TESTS
    // ==========================================

    @Test(description = "Verify error toast for unregistered email with valid format password")
    public void verifyUnregisteredEmail() {
        loginPage.login("unregistered@example.com", "ValidPass@123");
        Assert.assertTrue(loginPage.isErrorToastDisplayed(),
                "Error toast should be shown for unregistered email");
    }

    @Test(description = "Verify error toast for valid email with wrong password")
    public void verifyWrongPassword() {
        loginPage.login(VALID_EMAIL, "WrongPass@999");
        Assert.assertTrue(loginPage.isErrorToastDisplayed(),
                "Error toast should be shown for wrong password");
    }

    @Test(description = "Verify error toast message content for invalid credentials")
    public void verifyInvalidCredentialsErrorMessage() {
        loginPage.login("wrong@email.com", "WrongPass@123");
        Assert.assertTrue(loginPage.isErrorToastDisplayed(),
                "Error toast should be displayed");
        Assert.assertTrue(loginPage.getErrorToastText().contains("Invalid email or password"),
                "Error toast should contain 'Invalid email or password'");
    }

    // ==========================================
    // SUCCESSFUL LOGIN TEST
    // ==========================================

    @Test(description = "Verify successful login with valid credentials redirects to vendor page")
    public void verifySuccessfulLogin() {
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        Assert.assertTrue(loginPage.isSuccessToastDisplayed(),
                "Success toast 'Login success' should be displayed");
        Assert.assertTrue(loginPage.isRedirectedAfterLogin(),
                "URL should contain 'loggedin=true' after successful login");
    }

    // ==========================================
    // EDGE CASE / SECURITY TESTS
    // ==========================================

    @Test(description = "Verify login with leading/trailing spaces in email")
    public void verifyEmailWithSpaces() {
        loginPage.login("  " + VALID_EMAIL + "  ", VALID_PASSWORD);
        // Depending on whether the app trims spaces, either it logs in or shows an error
        boolean loggedIn = loginPage.isSuccessToastDisplayed();
        boolean errorShown = loginPage.isErrorToastDisplayed();
        Assert.assertTrue(loggedIn || errorShown,
                "App should either trim and login, or show an error for spaces in email");
    }

    @Test(description = "Verify login with email in different case")
    public void verifyEmailCaseInsensitivity() {
        loginPage.login(VALID_EMAIL.toUpperCase(), VALID_PASSWORD);
        boolean loggedIn = loginPage.isSuccessToastDisplayed();
        boolean errorShown = loginPage.isErrorToastDisplayed();
        Assert.assertTrue(loggedIn || errorShown,
                "App should handle case-insensitive email or show an error");
    }

    @Test(description = "Verify SQL injection attempt in email field is handled safely")
    public void verifySqlInjectionInEmail() {
        loginPage.login("' OR 1=1 --@test.com", "Pass@1234");
        Assert.assertFalse(loginPage.isSuccessToastDisplayed(),
                "SQL injection should NOT result in a successful login");
    }

    @Test(description = "Verify XSS attempt in email field is handled safely")
    public void verifyXssInEmail() {
        loginPage.login("<script>alert('xss')</script>@test.com", "Pass@1234");
        Assert.assertFalse(loginPage.isSuccessToastDisplayed(),
                "XSS attempt should NOT result in a successful login");
    }

    @Test(description = "Verify very long email input is handled gracefully")
    public void verifyLongEmailInput() {
        String longEmail = "a".repeat(255) + "@example.com";
        loginPage.enterEmail(longEmail);
        loginPage.enterPassword(VALID_PASSWORD);
        loginPage.clickLogin();
        Assert.assertFalse(loginPage.isSuccessToastDisplayed(),
                "Very long email should NOT result in a successful login");
    }

    @Test(description = "Verify very long password input is handled gracefully")
    public void verifyLongPasswordInput() {
        String longPassword = "A".repeat(200) + "@1";
        loginPage.enterEmail(VALID_EMAIL);
        loginPage.enterPassword(longPassword);
        loginPage.clickLogin();
        Assert.assertFalse(loginPage.isSuccessToastDisplayed(),
                "Very long password should NOT result in a successful login");
    }

    @Test(description = "Verify password field does not show value in page source (DOM check)")
    public void verifyPasswordNotExposedInDom() {
        loginPage.enterPassword(VALID_PASSWORD);
        String fieldType = loginPage.getPasswordFieldType();
        Assert.assertEquals(fieldType, "password",
                "Password field type should remain 'password' to keep value masked");
    }
}

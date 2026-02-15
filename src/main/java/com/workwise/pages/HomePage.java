package com.workwise.pages;

import com.workwise.utils.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final String URL = "https://letsworkwise.com/";

    private final By bookACallHeaderBtn = By.cssSelector("header button");
    private final By loginTab = By.xpath("//div[@role='dialog']//button[text()='Login']");
    private final By bookACallTab = By.xpath("//div[@role='dialog']//button[text()='Book A Call']");
    private final By modalCloseBtn = By.xpath("//div[@role='dialog']//button[text()='Close' or @aria-label='Close']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isBookACallButtonDisplayed() {
        return isDisplayed(bookACallHeaderBtn);
    }

    public void clickBookACall() {
        click(bookACallHeaderBtn);
    }

    public boolean isLoginTabDisplayed() {
        return isDisplayed(loginTab);
    }

    public boolean isBookACallTabDisplayed() {
        return isDisplayed(bookACallTab);
    }

    public LoginPage clickLoginTab() {
        click(loginTab);
        return new LoginPage(driver);
    }

    public void closeModal() {
        click(modalCloseBtn);
    }
}

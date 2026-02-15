package com.workwise.pages;

import com.workwise.utils.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class SearchVendorPage extends BasePage {

    private static final String URL = "http://15.206.254.103:3000/vendor/all";

    // Header
    private final By pageHeading = By.cssSelector("h1");
    private final By generateRfqFromBoqLink = By.id("generate_rfq_from_boq-vendor_header-vendor_search_page");

    // Search box
    private final By searchTextbox = By.id("search_vendors-search_bar-vendor_search_page");
    private final By searchDropdown = By.cssSelector(".search_results_autocomplete");
    private final By selectOptionHint = By.xpath("//p[text()='Select an option from dropdown']");

    // Search dropdown - Product List
    private final By productListHeading = By.xpath("//div[contains(@class,'search_results_autocomplete')]//h2[text()='Product List']");
    private final By productListItems = By.cssSelector(".search_results_autocomplete li[id^='product_list_item_']");
    private final By productListItemNames = By.cssSelector(".search_results_autocomplete li[id^='product_list_item_'] h3");
    private final By productListItemCategories = By.cssSelector(".search_results_autocomplete li[id^='product_list_item_'] p");

    // Search dropdown - Category List
    private final By categoryListHeading = By.xpath("//div[contains(@class,'search_results_autocomplete')]//h2[text()='Category List']");
    private final By categoryListItems = By.cssSelector(".search_results_autocomplete li[id^='category_list_item_']");
    private final By categoryListItemNames = By.cssSelector(".search_results_autocomplete li[id^='category_list_item_'] h3");

    // Category buttons (12 categories - rendered as div[role='button'])
    private final By allCategoriesHeading = By.xpath("//h2[text()='All Categories']");
    private final By categoryButtons = By.cssSelector("[aria-label='product-categories-section'] div[role='button']");

    // Related categories
    private final By relatedCategoriesHeading = By.xpath("//h5[text()='Related Categories']");
    private final By relatedCategoryChips = By.xpath("//h5[text()='Related Categories']/following-sibling::div//h6");

    // "You may also be interested in" carousel
    private final By carouselHeading = By.xpath("//h3[text()='You may also be interested in']");
    private final By carouselPreviousButton = By.xpath("//h3[text()='You may also be interested in']/following-sibling::div//button[text()='Previous']");
    private final By carouselNextButton = By.xpath("//h3[text()='You may also be interested in']/following-sibling::div//button[text()='Next']");
    private final By carouselProductLinks = By.xpath("//h3[text()='You may also be interested in']/following-sibling::div//a");

    public SearchVendorPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public String getPageHeading() {
        return getText(pageHeading);
    }

    public boolean isPageHeadingDisplayed() {
        return isDisplayed(pageHeading);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    // --- Search ---

    public boolean isSearchBoxDisplayed() {
        return isDisplayed(searchTextbox);
    }

    public String getSearchBoxPlaceholder() {
        return waitForElement(searchTextbox).getAttribute("placeholder");
    }

    public void searchProduct(String text) {
        WebElement searchBox = waitForElement(searchTextbox);
        searchBox.clear();
        for (char c : text.toCharArray()) {
            searchBox.sendKeys(String.valueOf(c));
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
        }
    }

    public void clearSearch() {
        WebElement searchBox = waitForElement(searchTextbox);
        searchBox.clear();
        searchBox.sendKeys(Keys.BACK_SPACE);
    }

    public boolean isSearchDropdownDisplayed() {
        return isDisplayed(selectOptionHint);
    }

    // --- Product List results ---

    public boolean isProductListDisplayed() {
        return isDisplayed(productListHeading);
    }

    public List<String> getProductListResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productListHeading));
        List<WebElement> items = driver.findElements(productListItemNames);
        return items.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<String> getProductListCategories() {
        List<WebElement> items = driver.findElements(productListItemCategories);
        return items.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public boolean isProductInResults(String productName) {
        return getProductListResults().stream()
                .anyMatch(name -> name.equalsIgnoreCase(productName));
    }

    public String getFirstProductResult() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productListHeading));
        List<WebElement> items = driver.findElements(productListItemNames);
        return items.isEmpty() ? "" : items.get(0).getText();
    }

    public void clickProductResult(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productListHeading));
        By productItem = By.xpath("//div[contains(@class,'search_results_autocomplete')]//li[.//h3[text()='" + productName + "']]");
        click(productItem);
    }

    // --- Category List results ---

    public boolean isCategoryListDisplayed() {
        return isDisplayed(categoryListHeading);
    }

    public List<String> getCategoryListResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(categoryListHeading));
        List<WebElement> items = driver.findElements(categoryListItemNames);
        return items.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    // --- Category buttons ---

    public boolean isCategoryButtonsDisplayed() {
        return isDisplayed(allCategoriesHeading) && !driver.findElements(categoryButtons).isEmpty();
    }

    public List<String> getCategoryButtonNames() {
        List<WebElement> buttons = driver.findElements(categoryButtons);
        return buttons.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public int getCategoryButtonCount() {
        return driver.findElements(categoryButtons).size();
    }

    public void clickCategoryButton(String categoryName) {
        By button = By.xpath("//div[@role='button'][.//h5[text()='" + categoryName + "']]");
        click(button);
    }

    // --- Related categories ---

    public boolean isRelatedCategoriesDisplayed() {
        return isDisplayed(relatedCategoriesHeading);
    }

    public List<String> getRelatedCategoryNames() {
        List<WebElement> chips = driver.findElements(relatedCategoryChips);
        return chips.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void clickRelatedCategory(String categoryName) {
        By chip = By.xpath("//h5[text()='Related Categories']/following-sibling::div//h6[text()='" + categoryName + "']");
        click(chip);
    }

    // --- Generate RFQ from BOQ link ---

    public boolean isGenerateRfqFromBoqLinkDisplayed() {
        return isDisplayed(generateRfqFromBoqLink);
    }

    public String getGenerateRfqFromBoqLinkHref() {
        return waitForElement(generateRfqFromBoqLink).getAttribute("href");
    }

    // --- Carousel ---

    public boolean isCarouselDisplayed() {
        return isDisplayed(carouselHeading);
    }

    public void clickCarouselPrevious() {
        click(carouselPreviousButton);
    }

    public void clickCarouselNext() {
        click(carouselNextButton);
    }

    public boolean isCarouselPreviousButtonDisplayed() {
        return isDisplayed(carouselPreviousButton);
    }

    public boolean isCarouselNextButtonDisplayed() {
        return isDisplayed(carouselNextButton);
    }
}

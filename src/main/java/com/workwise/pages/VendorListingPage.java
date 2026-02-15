package com.workwise.pages;

import com.workwise.utils.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class VendorListingPage extends BasePage {

    // --- Sidebar Filters ---
    private final By filtersHeading = By.cssSelector("aside h4");
    private final By premiumRadio = By.id("subscription-premium");
    private final By verifiedRadio = By.id("filter-verified");
    private final By searchVendorsTextbox = By.id("search_vendor_name-filters-vendor_search_page");
    private final By productMakeSelect = By.id("product_make_filter-filters-vendor_search_page");
    private final By myVendorsSelect = By.id("my_vendors_filter-filters-vendor_search_page");
    private final By countryField = By.cssSelector("input[name='country']");
    private final By stateField = By.cssSelector("input[name='state']");
    private final By cityField = By.cssSelector("input[name='city']");
    private final By vendorTypeTextbox = By.cssSelector("input[placeholder='Search vendor types...']");
    private final By previouslyWorkedWithSelect = By.id("previously_worked_filter-filters-vendor_search_page");
    private final By vendorApprovedByTextbox = By.cssSelector("input[placeholder='Search Approved Vendors']");

    // --- Main vendor listing ---
    private final By availableVendorsHeading = By.cssSelector("h2.fs-5");
    private final By selectAllCheckbox = By.id("select_all_vendors-vendor_list-vendor_search_page");
    private final By viewMyDraftsLink = By.id("view_current_rfq-vendor_actions-vendor_search_page");
    private final By vendorCheckboxes = By.cssSelector("input[id^='select_vendor_']");
    private final By vendorCards = By.cssSelector("div.list_item.item-vendors");

    // Vendor card elements
    private final By vendorNames = By.cssSelector(".list_item.item-vendors h4 span.text-truncate");
    private final By premiumBadges = By.xpath("//span[contains(text(),'Premium Vendor')]");
    private final By verifiedBadges = By.xpath("//span[text()='Verified']");
    private final By vendorLocations = By.cssSelector(".list_item.item-vendors .mdl-con-text p:first-child");
    private final By viewDetailsButtons = By.cssSelector("a[id^='view_details_']");
    private final By contactInfoButtons = By.cssSelector("a[id^='contact_info_']");

    // Add to RFQ button (it's an <a> tag, not a <button>)
    private final By addVendorsToRfqButton = By.id("add_vendors_to_rfq-vendor_actions-vendor_search_page");

    // "You may also be interested in" carousel
    private final By carouselHeading = By.xpath("//h3[text()='You may also be interested in']");
    private final By carouselPreviousButton = By.xpath("//h3[text()='You may also be interested in']/following-sibling::div//button[text()='Previous']");
    private final By carouselNextButton = By.xpath("//h3[text()='You may also be interested in']/following-sibling::div//button[text()='Next']");

    // Vendors by City
    private final By vendorsByCityHeading = By.xpath("//h3[contains(text(),'Vendors by City')]");
    private final By cityButtons = By.cssSelector(".container.my-4 button.btn-outline-primary");

    public VendorListingPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(availableVendorsHeading));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // --- Heading ---

    public String getAvailableVendorsHeading() {
        return getText(availableVendorsHeading);
    }

    public boolean isAvailableVendorsHeadingDisplayed() {
        return isDisplayed(availableVendorsHeading);
    }

    // --- Sidebar Filter Actions ---

    public void clickPremiumFilter() {
        click(premiumRadio);
    }

    public boolean isPremiumFilterDisplayed() {
        return isDisplayed(premiumRadio);
    }

    public void clickVerifiedFilter() {
        click(verifiedRadio);
    }

    public boolean isVerifiedFilterDisplayed() {
        return isDisplayed(verifiedRadio);
    }

    public void searchVendor(String name) {
        type(searchVendorsTextbox, name);
    }

    public boolean isSearchVendorsDisplayed() {
        return isDisplayed(searchVendorsTextbox);
    }

    public void selectProductMake(String make) {
        click(productMakeSelect);
        By option = By.xpath("//select[@id='product_make_filter-filters-vendor_search_page']//option[contains(text(),'" + make + "')]");
        click(option);
    }

    public void selectMyVendors(String value) {
        click(myVendorsSelect);
        By option = By.xpath("//select[@id='my_vendors_filter-filters-vendor_search_page']//option[contains(text(),'" + value + "')]");
        click(option);
    }

    public void selectCountry(String country) {
        type(countryField, country);
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        // Click the matching option from dropdown
        By option = By.xpath("//input[@placeholder='Select or type a country']/following-sibling::*//li[contains(text(),'" + country + "')]");
        try {
            click(option);
        } catch (Exception e) {
            // If no dropdown option, just press enter
            waitForElement(countryField).sendKeys(org.openqa.selenium.Keys.ENTER);
        }
    }

    public void selectState(String state) {
        type(stateField, state);
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        By option = By.xpath("//input[@placeholder='Select or type a state']/following-sibling::*//li[contains(text(),'" + state + "')]");
        try {
            click(option);
        } catch (Exception e) {
            waitForElement(stateField).sendKeys(org.openqa.selenium.Keys.ENTER);
        }
    }

    public void selectCity(String city) {
        type(cityField, city);
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        By option = By.xpath("//input[@placeholder='Select or type a city']/following-sibling::*//li[contains(text(),'" + city + "')]");
        try {
            click(option);
        } catch (Exception e) {
            waitForElement(cityField).sendKeys(org.openqa.selenium.Keys.ENTER);
        }
    }

    public void selectLocation(String country, String state, String city) {
        if (country != null && !country.isEmpty()) selectCountry(country);
        if (state != null && !state.isEmpty()) selectState(state);
        if (city != null && !city.isEmpty()) selectCity(city);
    }

    public void searchVendorType(String vendorType) {
        type(vendorTypeTextbox, vendorType);
    }

    public void selectPreviouslyWorkedWith(String value) {
        click(previouslyWorkedWithSelect);
        By option = By.xpath("//select[@id='previously_worked_filter-filters-vendor_search_page']//option[contains(text(),'" + value + "')]");
        click(option);
    }

    public void typeVendorApprovedBy(String text) {
        type(vendorApprovedByTextbox, text);
    }

    public boolean isFiltersHeadingDisplayed() {
        return isDisplayed(filtersHeading);
    }

    // --- Vendor Selection ---

    public void selectAllVendors() {
        WebElement checkbox = waitForElement(selectAllCheckbox);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void deselectAllVendors() {
        WebElement checkbox = waitForElement(selectAllCheckbox);
        if (checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public boolean isSelectAllChecked() {
        return waitForElement(selectAllCheckbox).isSelected();
    }

    public void selectVendorByName(String vendorName) {
        By label = By.xpath("//label[contains(.,'By " + vendorName + "')]//input[@type='checkbox']");
        WebElement cb = waitForElement(label);
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public void deselectVendorByName(String vendorName) {
        By label = By.xpath("//label[contains(.,'By " + vendorName + "')]//input[@type='checkbox']");
        WebElement cb = waitForElement(label);
        if (cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isVendorSelected(String vendorName) {
        By label = By.xpath("//label[contains(.,'By " + vendorName + "')]//input[@type='checkbox']");
        try {
            return waitForElement(label).isSelected();
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getVendorNames() {
        waitForPageToLoad();
        List<WebElement> names = driver.findElements(vendorNames);
        return names.stream()
                .map(WebElement::getText)
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }

    public int getVendorCount() {
        return driver.findElements(vendorCheckboxes).size();
    }

    // --- Vendor badges ---

    public boolean isVendorPremium(String vendorName) {
        By badge = By.xpath("//h4[.//span[contains(text(),'" + vendorName + "')]]//span[contains(text(),'Premium Vendor')]");
        try {
            return driver.findElement(badge).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isVendorVerified(String vendorName) {
        By badge = By.xpath("//h4[.//span[contains(text(),'" + vendorName + "')]]//span[text()='Verified']");
        try {
            return driver.findElement(badge).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getPremiumVendorCount() {
        return driver.findElements(premiumBadges).size();
    }

    public int getVerifiedVendorCount() {
        return driver.findElements(verifiedBadges).size();
    }

    // --- Vendor card info ---

    public String getVendorLocation(String vendorName) {
        By location = By.xpath("//div[contains(@class,'list_item')][.//span[contains(text(),'" + vendorName + "')]]//p[contains(text(),'Location')]");
        try {
            return getText(location);
        } catch (Exception e) {
            return "";
        }
    }

    // --- Actions ---

    public void clickViewDetails(String vendorName) {
        By button = By.xpath("//div[contains(@class,'list_item')][.//span[contains(text(),'" + vendorName + "')]]//a[contains(text(),'View Details')]");
        click(button);
    }

    public void clickContactInfo(String vendorName) {
        By button = By.xpath("//div[contains(@class,'list_item')][.//span[contains(text(),'" + vendorName + "')]]//a[contains(text(),'Contact Info')]");
        click(button);
    }

    public boolean isViewDetailsDisplayed() {
        return !driver.findElements(viewDetailsButtons).isEmpty();
    }

    public boolean isContactInfoDisplayed() {
        return !driver.findElements(contactInfoButtons).isEmpty();
    }

    public int getViewDetailsButtonCount() {
        return driver.findElements(viewDetailsButtons).size();
    }

    public int getContactInfoButtonCount() {
        return driver.findElements(contactInfoButtons).size();
    }

    public boolean isViewMyDraftsDisplayed() {
        return isDisplayed(viewMyDraftsLink);
    }

    public void clickViewMyDrafts() {
        click(viewMyDraftsLink);
    }

    // --- Add Vendors to RFQ ---

    public boolean isAddVendorsToRfqButtonDisplayed() {
        try {
            return driver.findElement(addVendorsToRfqButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getAddVendorsToRfqButtonText() {
        return getText(addVendorsToRfqButton);
    }

    public void clickAddVendorsToRFQ() {
        click(addVendorsToRfqButton);
    }

    public int getSelectedVendorCount() {
        String buttonText = getAddVendorsToRfqButtonText();
        // Extract number from "Add X Vendors to RFQ"
        String[] parts = buttonText.split("\\s+");
        for (String part : parts) {
            try {
                return Integer.parseInt(part);
            } catch (NumberFormatException ignored) {}
        }
        return 0;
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

    // --- Vendors by City ---

    public boolean isVendorsByCityDisplayed() {
        return isDisplayed(vendorsByCityHeading);
    }

    public String getVendorsByCityHeadingText() {
        return getText(vendorsByCityHeading);
    }

    public List<String> getCityButtonNames() {
        List<WebElement> buttons = driver.findElements(cityButtons);
        return buttons.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void clickCityButton(String city) {
        By button = By.xpath("//button[contains(@class,'btn-outline-primary') and contains(text(),'" + city + "')]");
        click(button);
    }
}

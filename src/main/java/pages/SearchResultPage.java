package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage extends BasePage {

    private final By firstProductTitle = By.cssSelector(".s-card__title span.su-styled-text, .s-item__title");

    private final By filtersAppliedDropdownButton = By.cssSelector("button.x-flyout__button, .srp-multi-aspect__flyout__btn-label");

    private final By keywordFilterTag = By.xpath("//span[@class='BOLD' and text()='macbook'] | //li[contains(@class, 'srp-carousel-list')]//div[contains(text(), 'macbook')]");

    private final By priceFilterTagFlyout = By.xpath("//a[contains(text(), 'IDR1,000,000.00 to IDR10,000,000.00')]");

    private final By usedFilterTagFlyout = By.xpath("//a[contains(text(), 'Used')]");

    public SearchResultPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return waitForElementToBeVisible(firstProductTitle).isDisplayed();
    }

    public String getFirstResultTitleText() {
        return readText(firstProductTitle);
    }

    public boolean areFilterTagsDisplayed() {
        boolean isKeywordTagVisible = waitForElementToBeVisible(keywordFilterTag).isDisplayed();

        scrollToElement(filtersAppliedDropdownButton);
        click(filtersAppliedDropdownButton);

        boolean isPriceTagVisible = waitForElementToBeVisible(priceFilterTagFlyout).isDisplayed();
        boolean isUsedTagVisible = waitForElementToBeVisible(usedFilterTagFlyout).isDisplayed();

        return isKeywordTagVisible && isPriceTagVisible && isUsedTagVisible;
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductListPage extends BasePage {

    private final By advancedSearchLink = By.className("gh-search-button__advanced-link");
    private final By inputName = By.xpath("//*[@id=\"_nkw\"]");
    private final By minPriceInput = By.xpath("//*[@id=\"s0-1-20-5[2]-@range-comp[]-@range-textbox[]-textbox\"]");
    private final By maxPriceInput = By.xpath("//*[@id=\"s0-1-20-5[2]-@range-comp[]-@range-textbox[]_1-textbox\"]");
    private final By usedConditionCheckbox = By.xpath("/html/body/div[2]/div/main/form/fieldset[5]/div[2]/label");
    private final By worldwideLocationRadio = By.xpath("/html/body/div[2]/div/main/form/fieldset[8]/div[4]/label");
    private final By applyButton = By.xpath("/html/body/div[2]/div/main/form/div[2]/button");

    public ProductListPage(WebDriver driver) {
        super(driver);
    }

    public void openAdvancedFilters() {
        click(advancedSearchLink);
    }

    public void applyFilters(String keyword, String minPrice, String maxPrice) {
        // 1. Masukkan kata kunci pencarian
        scrollToElement(inputName);
        writeText(inputName, keyword);

        // 2. Scroll dan Filter Price
        scrollToElement(minPriceInput);
        writeText(minPriceInput, minPrice);
        writeText(maxPriceInput, maxPrice);

        // 3. Scroll dan Filter Condition
        scrollToElement(usedConditionCheckbox);
        click(usedConditionCheckbox);

        // 4. Scroll dan Filter Location
        scrollToElement(worldwideLocationRadio);
        click(worldwideLocationRadio);

        // 5. Scroll ke tombol Apply dan eksekusi klik
        scrollToElement(applyButton);
        click(applyButton);
    }
}
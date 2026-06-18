package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {

    // 1. Deklarasi semua locator yang Anda temukan
    private final By electronicsLink = By.linkText("Electronics");
    private final By cellPhonesLink = By.linkText("Cell Phones & Accessories");
    private final By searchBar = By.id("gh-ac");
    private final By searchButton = By.id("gh-search-btn");
    private final By categoryDropdown = By.id("gh-cat");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Aksi Skenario 1: Navigasi langsung lewat link [cite: 42, 44]
    public void goToCellPhonesCategory() {
        click(electronicsLink);
        click(cellPhonesLink);
    }

    // Aksi Skenario 2: Melakukan pencarian berdasarkan keyword dan kategori [cite: 49, 51, 52]
    public void searchProductWithCategory(String keyword, String categoryName) {
        writeText(searchBar, keyword);

        // Menggunakan Select class bawaan Selenium dan diselaraskan dengan metode BasePage
        Select select = new Select(waitForElementToBeVisible(categoryDropdown));
        select.selectByVisibleText(categoryName);

        click(searchButton);
    }
}
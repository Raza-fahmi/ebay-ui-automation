package tests;

import pages.HomePage;
import pages.ProductListPage;
import pages.SearchResultPage;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario1FilterTest extends BaseTest {

    @Test
    public void testProductCategoryWithMultipleFilters() {
        HomePage homePage = new HomePage(getDriver());
        ProductListPage productListPage = new ProductListPage(getDriver());
        SearchResultPage searchResultPage = new SearchResultPage(getDriver());

        String keyword = ConfigReader.getProperty("searchKeyword");
        String minPrice = ConfigReader.getProperty("filterPriceMin");
        String maxPrice = ConfigReader.getProperty("filterPriceMax");

        // 2. Jalankan Alur Skenario 1
        homePage.goToCellPhonesCategory();
        productListPage.openAdvancedFilters();
        productListPage.applyFilters(keyword, minPrice, maxPrice);

        // 3. KODE ASERSI: Memvalidasi bahwa tag filter aktif muncul di UI halaman hasil penelusuran
        Assert.assertTrue(searchResultPage.areFilterTagsDisplayed(),
                "Gagal memverifikasi filter! Salah satu atau semua filter tag (Keyword, Price, Used) tidak muncul di halaman hasil.");
    }
}
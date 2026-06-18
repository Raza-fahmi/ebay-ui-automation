package tests;

import pages.HomePage;
import pages.SearchResultPage;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario2SearchTest extends BaseTest {

    @Test
    public void testProductSearchWithCategory() {
        HomePage homePage = new HomePage(getDriver());
        SearchResultPage searchResultPage = new SearchResultPage(getDriver());

        // 1. Ambil data dinamis dari config.properties
        String keyword = ConfigReader.getProperty("searchKeyword");
        String category = ConfigReader.getProperty("searchCategory");

        // 2. Jalankan Alur Skenario 2
        homePage.searchProductWithCategory(keyword, category);

        // 3. Verifikasi halaman berhasil dimuat
        Assert.assertTrue(searchResultPage.isPageLoaded(), "Halaman hasil pencarian gagal dimuat!");

        // 4. Verifikasi nama hasil pertama cocok dengan string pencarian (Case-Insensitive)
        String actualTitle = searchResultPage.getFirstResultTitleText().toLowerCase();
        Assert.assertTrue(actualTitle.contains(keyword.toLowerCase()),
                "Nama produk pertama '" + actualTitle + "' tidak cocok dengan kata kunci '" + keyword + "'");
    }
}
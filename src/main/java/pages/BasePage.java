package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Constructor untuk mengoper WebDriver dari BaseTest ke kelas Page
    public BasePage(WebDriver driver) {
        this.driver = driver;
        // Kita set default Explicit Wait 15 detik untuk menangani rendering UI yang lambat
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Fungsi pembungkus untuk klik elemen setelah dipastikan siap di-klik
    protected void click(By locator) {
        waitForElementToBeClickable(locator).click();
    }

    // Fungsi pembungkus untuk mengetik teks setelah elemen dipastikan visible dan bersih
    protected void writeText(By locator, String text) {
        WebElement element = waitForElementToBeVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Fungsi pembungkus untuk mengambil teks (Assertion)
    protected String readText(By locator) {
        return waitForElementToBeVisible(locator).getText();
    }

    // Menunggu elemen hingga muncul di DOM dan terlihat di layar (Visible)
    protected WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Menunggu elemen hingga siap menerima aksi klik (Clickable)
    protected WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Mengambil kumpulan banyak elemen (misalnya untuk mengecek filter tags yang aktif)
    protected List<WebElement> waitForElementsToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    // Fungsi untuk melakukan scroll hingga elemen terlihat di layar
    protected void scrollToElement(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        // Berikan jeda sangat singkat (500ms) agar transisi scroll selesai sempurna
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // Fallback catch block manual
        }
    }
}
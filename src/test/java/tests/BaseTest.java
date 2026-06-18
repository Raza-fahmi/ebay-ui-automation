package tests;

import utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    // ThreadLocal digunakan agar driver aman jika suatu saat Anda melakukan run secara paralel
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public WebDriver getDriver() {
        return driverThread.get();
    }

    @BeforeMethod
    public void setUp() {
        WebDriver driver;
        String browserType = ConfigReader.getProperty("browser").toLowerCase();
        int timeout = Integer.parseInt(ConfigReader.getProperty("timeout"));

        // Inisialisasi Browser secara dinamis berdasarkan config.properties
        // Selenium 4 sudah memiliki Selenium Manager internal, tidak perlu WebDriverManager eksternal lagi
        switch (browserType) {
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "chrome":
            default:
                driver = new ChromeDriver();
                break;
        }

        driverThread.set(driver);

        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));

        // Navigasi awal ke base URL secara dinamis
        getDriver().get(ConfigReader.getProperty("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThread.remove();
        }
    }
}
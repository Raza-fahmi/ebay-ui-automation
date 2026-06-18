package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        // Setup lokasi output report
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/ExtentReport.html");
        sparkReporter.config().setDocumentTitle("QA UI Automation Report");
        sparkReporter.config().setReportName("User Interview Execution Report");
        sparkReporter.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Framework", "Selenium Gradle");
        extent.setSystemInfo("Environment", "Production/Staging Test");
        extent.setSystemInfo("Author", "QA Candidate");
    }

    @Override
    public void onTestStart(ITestResult result) {
        // Membuat node log baru setiap skrip test dimulai
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().log(Status.PASS, "Test Case: " + result.getName() + " PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        testThread.get().log(Status.FAIL, "Test Case: " + result.getName() + " FAILED");
        testThread.get().log(Status.FAIL, result.getThrowable());
        // Opsional: Anda bisa menyematkan fungsi screenshot WebDriver di sini nanti jika diperlukan
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Test Case: " + result.getName() + " SKIPPED");
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush(); // Menulis semua log ke dalam file HTML
        }
    }
}
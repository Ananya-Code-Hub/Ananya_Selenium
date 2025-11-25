package org.BaseTestLayer;

import com.aventstack.extentreports.ExtentTest;
import org.TestNGUtilities.ExtentReportManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


public class BaseTestClass {

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    protected static final Logger logger = LogManager.getLogger(BaseTestClass.class);
    public static WebDriver driver;
    public static Properties prop;
    int totaltests;
    int passedTests;
    int failedTests;
    int skippedTests;

    public void propConfiguration(){
        try {
            prop = new Properties();
            FileInputStream ip = new FileInputStream(System.getProperty("user.dir")+ "/src/main/java/com/crm"
                    + "/qa/config/config.properties");
            prop.load(ip);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite(ITestContext context) {
        String suiteName = context.getSuite().getName();
        String[] groups = context.getIncludedGroups();
        logger.info("Execution for the suited started :" + suiteName);
        ExtentReportManager.setupExtentReport();
        ExtentReportManager.getReport().setSystemInfo("suiteName", suiteName);
    }

    @BeforeMethod (alwaysRun = true)
    public void initBrow()
    {
        if(driver==null)
        {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
        }
        driver.get("https://www.saucedemo.com/");
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTest(ITestContext context) {
        String testName = context.getName();
        logger.info("Started execution of the test" + testName);
        ExtentReportManager.getReport().setSystemInfo("TestName ", testName);
    }



    @AfterMethod
    public void afterMethod(ITestResult result) {
        totaltests++;
        switch (result.getStatus()) {
            case ITestResult.FAILURE:
                failedTests++;
                ExtentReportManager.getTest().fail(result.getThrowable());
                break;
            case ITestResult.SKIP:
                skippedTests++;
                ExtentReportManager.getTest().skip(result.getThrowable());
                break;
            default:
                passedTests++;
                ExtentReportManager.getTest().pass("Test has been passed");
                break;
        }

        driver.quit();
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        int totalTestsConsidered = totaltests - skippedTests;
            double percentage = (double) passedTests / totalTestsConsidered * 100;
            System.out.println("Percentage" + percentage);
            ExtentReportManager.createCustomTable(String.valueOf(totaltests),
                    String.valueOf(passedTests),
                    String.valueOf(failedTests),
                    String.valueOf(skippedTests),
                    String.format("%.2f", percentage));
            ExtentReportManager.flushReport();
        }
}

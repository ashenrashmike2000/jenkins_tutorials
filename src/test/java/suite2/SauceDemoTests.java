package suite2;

import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;

import java.util.Objects;


public class SauceDemoTests {
    private WebDriver driver;

    //For demonstrating parameterized builds
    String browser = System.getProperty("browser");
    private static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;


    public void waitForPageLoaded() {
        ExpectedCondition<Boolean> expectation = driver -> {
            Assert.assertNotNull(driver);
            return ((JavascriptExecutor) driver)
                    .executeScript("return document.readyState")
                    .toString()
                    .equals("complete");
        };
        try {
            Thread.sleep(1000);
            WebDriverWait pageLoadWait = new WebDriverWait(driver, Duration.ofSeconds(PAGE_LOAD_TIMEOUT_SECONDS));
            pageLoadWait.until(expectation);
        } catch (Throwable error) {
            Assert.fail("Timeout waiting for Page Load Request to complete.");
        }
    }

    //Test to launch browser with url
    @Test(enabled = true, priority = 0)
    public void open() {
        String url = "https://www.saucedemo.com/";
        driver.get(url);
        waitForPageLoaded();
        String title = driver.getTitle();
        System.out.println(title);
        //My Store
        String header = "Swag Labs";
        AssertJUnit.assertEquals(header, title);

    }

    //Login

    @Test(enabled = true, priority = 1)
    public void login() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.className("btn_action")).click();
        Thread.sleep(1000);
        AssertJUnit.assertEquals("Products", driver.findElement(By.className("title")).getText());
    }

    //Before test
    @BeforeTest
    public void beforeTest() {

        //Instantiate browser based on user input

        if(!Objects.equals(browser, "") && browser != null) {
            if(browser.equalsIgnoreCase("Chrome")) {
                driver = new ChromeDriver();
                driver.manage().window().maximize();
            }
            else if(browser.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
                driver.manage().window().maximize();
            }
            else {
                System.out.println("Invalid option Selected hence defaulting to Chrome");
                browser = "Chrome";
                driver = new ChromeDriver();
                driver.manage().window().maximize();
            }
        }
        else {
            browser = "Chrome";
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
    }
    //hooks - to tear down after the test is executed
    @AfterTest
    public void afterTest() {
        driver.quit();
    }
}
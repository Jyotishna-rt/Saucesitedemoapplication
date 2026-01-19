package Baseclass;

import PageObjectModel.loginFunctionality;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utilities.browserSetup;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class baseClass
{
    public static WebDriver driver;

    @BeforeSuite
    public void setbrowser() throws IOException {
        // driver= browserSetup.setup("chrome", driver , "https://sso.hostbooks.com/");

//All Page Objects will now work without popup interruption ✅
           ChromeOptions options = new ChromeOptions();
        // 🔹 Use fresh Chrome profile (IMPORTANT)
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver = browserSetup.setup("--incognito", driver, "https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

    }

    @AfterSuite
    public void tear() throws InterruptedException {
        browserSetup.teardown(driver);
        //   driver.quit();
    }
}

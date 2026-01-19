package PageObjectModel;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class addtoCartFunctionality {

    WebDriver driver;
    WebDriverWait wait;

    public addtoCartFunctionality(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // PageFactory for POM
    }


    @FindBy(xpath = "//*[@id=\"item_3_title_link\"]/div")
    WebElement tshirt;


    @FindBy(xpath = "//*[@id=\"add-to-cart\"]")
    WebElement cart;

    public void scrollToPageEnd() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

    }
    public void setaddtocart(){
        wait.until(ExpectedConditions.visibilityOf(tshirt));
        tshirt.click();
        cart.click();
    }


}

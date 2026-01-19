package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class goToShoppingCartFunctionality {
    WebDriver driver;
    WebDriverWait wait;

    public goToShoppingCartFunctionality(WebDriver driver, Class<goToShoppingCartFunctionality> goToShoppingCartFunctionalityClass) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // PageFactory for POM
    }

    @FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a")
    WebElement gotocart;

    @FindBy(xpath = "//*[@id=\"checkout\"]")
    WebElement checkoutbutton;

    @FindBy(xpath = "//*[@id=\"first-name\"]")
    WebElement username;

    @FindBy(xpath = "//*[@id=\"last-name\"]")
    WebElement lastname;

    @FindBy(xpath = "//*[@id=\"postal-code\"]")
    WebElement zipcode;

    @FindBy(xpath = "//*[@id=\"continue\"]")
    WebElement continuebutton;

    public void setgoToShoppingCartFunctionality(){
        gotocart.click();
        checkoutbutton.click();
    }

    public void detailsfill(String firstname, String Lastname, String pincode){
        wait.until(ExpectedConditions.visibilityOf(username));
        username.sendKeys(firstname);
        lastname.sendKeys(Lastname);
        zipcode.sendKeys(pincode);
        continuebutton.click();
    }

}

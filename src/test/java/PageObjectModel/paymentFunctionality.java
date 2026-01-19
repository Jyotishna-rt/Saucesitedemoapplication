package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class paymentFunctionality
{

    WebDriver driver;
    WebDriverWait wait;

    public paymentFunctionality(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // PageFactory for POM
    }

    //dont want to payment that's why cancelling
//    @FindBy(xpath = "//*[@id=\"cancel\"]")
//    WebElement cancelbutton;

    @FindBy(xpath = "//*[@id=\"finish\"]")
    WebElement Finishbutton;


    //backhome

    @FindBy(xpath = "//*[@id=\"back-to-products\"]")
    WebElement backhomebutton;

    public void setpaymentfunctionality(){
     //   cancelbutton.click();

        wait.until(ExpectedConditions.visibilityOf(Finishbutton));
        Finishbutton.click();
        backhomebutton.click();
    }
}

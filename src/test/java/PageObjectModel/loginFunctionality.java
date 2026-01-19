package PageObjectModel;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginFunctionality {
    WebDriver driver;
    WebDriverWait wait;

    public loginFunctionality(WebDriver driver, Class<loginFunctionality> loginFunctionalityClass) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // PageFactory for POM
    }

   @FindBy(xpath = "//*[@id=\"user-name\"]")
    WebElement username;


    @FindBy(xpath = "//*[@id=\"password\"]")
    WebElement password;


    @FindBy(xpath = "//*[@id=\"login-button\"]")
    WebElement submit;

    public void setloginFunctionality(String email, String pass){
        username.sendKeys(email);
        password.sendKeys(pass);
        submit.click();

    }

}

package PageObjectModel;

import org.apache.commons.compress.archivers.zip.X000A_NTFS;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class aboutFunctionality {
    WebDriver driver;
    WebDriverWait wait;

    public aboutFunctionality(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // PageFactory for POM
    }


    @FindBy(xpath = "//*[@id=\"react-burger-menu-btn\"]")
    WebElement sideicon;

    @FindBy(xpath = "//*[@id=\"about_sidebar_link\"]")
    WebElement aboutbutton;


    public void setaboutFunctionality(){
        sideicon.click();
        aboutbutton.click();
    }
}

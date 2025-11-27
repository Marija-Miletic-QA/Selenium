package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogOutPage {

    WebDriver driver;

    WebElement logOutButton;

    public LogOutPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getLogOutButton() {
        return driver.findElement(By.linkText("Log Out"));
    }

    public void clickOnLogOutButton(){
        getLogOutButton().click();
    }
}

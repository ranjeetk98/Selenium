package parallel.threadLocal.DriverFactory;

import org.openqa.selenium.By;

public class LoginPage extends BaseTest {

    private By username = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.id("login");

    public void login(String user, String pass) {
        getDriver().findElement(username).sendKeys(user);
        getDriver().findElement(password).sendKeys(pass);
        getDriver().findElement(loginBtn).click();
    }
}


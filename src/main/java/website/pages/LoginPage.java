package website.pages;

import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

import static website.utils.DriverUtils.getDriver;

public class LoginPage {
    public By signInButton = By.xpath("//input[@type='submit']");
    public By usernameError = By.xpath("//span[text()='Please enter User Name']");
    public By passwordError = By.xpath("//span[text()='Please enter Password']");

    public void signInWithEmptyFields() {
        getDriver().findElement(signInButton).click();
    }
    public List<Boolean> getInlineErrors() {
        List <Boolean> errors = new ArrayList<>();
        errors.add(getDriver().findElement(usernameError).isDisplayed());
        errors.add(getDriver().findElement(passwordError).isDisplayed());
        return errors;
    }
}

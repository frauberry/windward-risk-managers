package website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

import static website.utils.DriverUtils.*;

public class HomePage {
    public By headerMenu = By.xpath("//div[contains(@class,'navbar_menu-dropdown')]");
    public By subMenu = By.xpath("//nav[contains(@class,'open')]//a");
    public List<Boolean> redirects = new ArrayList<>();
    public By search = By.id("search");
    public By searchButton = By.xpath("//input[@type='submit']");

    public void goThroughHeader() {
        List<WebElement> headerMenus = getDriver().findElements(headerMenu);
        for (int i = 0; i < headerMenus.size(); i++) {
            waitElementToBeClickable(headerMenu, 5);
            headerMenus = getDriver().findElements(headerMenu);
            headerMenus.get(i).click();
            List<WebElement> subMenus = getDriver().findElements(subMenu);
            for (int j = 0; j < subMenus.size(); j++) {
                if (j > 0) {
                    headerMenus = getDriver().findElements(headerMenu);
                    headerMenus.get(i).click();
                    waitElementToBeClickable(subMenu, 5);
                    subMenus = getDriver().findElements(subMenu);
                }
                String href = subMenus.get(j).getAttribute("href");
                subMenus.get(j).click();
                System.out.println("redirected to " + href);
                redirects.add(getDriver().getCurrentUrl().contains(href));
            }
        }
    }
    public void searchItem(String item) {
        getDriver().findElement(search).sendKeys(item);
        getDriver().findElement(searchButton).click();
    }

}

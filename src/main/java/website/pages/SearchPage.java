package website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static website.utils.DriverUtils.getDriver;

public class SearchPage {
    public By searchResult = By.xpath("//div[@class='search-result-items']");

    public List<WebElement> searchResults;

    public void searchForItemsInResults() {
        searchResults = getDriver().findElements(searchResult);
    }
}



import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;
import website.core.driver.DriverManager;
import website.pages.HomePage;
import website.pages.LoginPage;
import website.pages.SearchPage;

import static website.utils.DriverUtils.getDriver;

public class MyStepdefs {
    HomePage homePage = new HomePage();
    SearchPage searchPage = new SearchPage();
    LoginPage loginPage = new LoginPage();

    @Before
    public void setUp() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        DriverManager.start("chrome", headless);
    }

    @After
    public void tearDown() {
        DriverManager.stop();
    }

    @Given("User is on homepage")
    public void userIsOnHomepage() {
        getDriver().get("https://www.windwardrisk.com/");
    }

    @When("User goes through the header")
    public void userGoesThroughTheHeader() {
        homePage.goThroughHeader();
    }

    @Then("Corresponding pages should be displayed")
    public void correspondingPagesShouldBeDisplayed() {
        Assertions.assertThat(!homePage.redirects.contains(false)).isTrue();
    }

    @When("User searches for {string}")
    public void userSearchesFor(String item) {
        homePage.searchItem(item);
    }

    @Then("Corresponding items should be displayed")
    public void correspondingItemsShouldBeDisplayed() {
        searchPage.searchForItemsInResults();
        Assertions.assertThat(!searchPage.searchResults.isEmpty()).isTrue();
    }

    @Given("User is on Login page")
    public void userIsOnLoginPage() {
        getDriver().get("https://portal.windwardrisk.com/Login");
    }

    @When("ser signs in with empty fields")
    public void serSignsInWithEmptyFields() {
        loginPage.signInWithEmptyFields();
    }

    @Then("Inline Errors should be displayed")
    public void inlineErrorsShouldBeDisplayed() {
        Assertions.assertThat(!loginPage.getInlineErrors().contains(false)).isTrue();
    }
}

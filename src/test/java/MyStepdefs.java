import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;
import website.core.driver.DriverManager;
import website.pages.HomePage;

import static website.utils.DriverUtils.getDriver;

public class MyStepdefs {
    HomePage homePage = new HomePage();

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
}

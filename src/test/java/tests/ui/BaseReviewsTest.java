package tests.ui;

import core.DriverFactory;
import core.SearchConfig;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import page.ReviewsPage;

public abstract class BaseReviewsTest {

    protected WebDriver driver;
    protected ReviewsPage reviewsPage;

    @Before
    public void setUp() {
        driver = DriverFactory.create();
        reviewsPage = new ReviewsPage(driver);
        driver.get(SearchConfig.getFeedbackUrl());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}

package page;
import core.SearchConfig;
import core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {

    protected final Waits wait;
    protected final WebDriver driver;

    protected BasePage (WebDriver driver) {
        this.driver = driver;
        this.wait = new Waits(driver, SearchConfig.getDefaultTimeout());
    }

    //Открыть дропдаун и выбрать значение из списка
    public void selectDropdownValue(By dropdownButton, By optionLocator, String optionText) {
        wait.clickable(dropdownButton).click();
        WebElement option = wait.visibleWithText(optionLocator, optionText);
        scrollToElement(option);

        option.click();
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'nearest'});", element);
    }

}

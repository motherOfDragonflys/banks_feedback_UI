package core;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Waits {
    private final WebDriverWait wait;

    public Waits(WebDriver driver, long timeoutSeconds) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    //Ожидание отсутствия элемента; true — так и не появился за таймаут
    public boolean isInvisible(By locator) {
        try {
            return wait.until(d -> d.findElements(locator).isEmpty());
        } catch (TimeoutException e) {
            return false;
        }
    }

    //Дожидается, пока условие станет истинным
    public boolean untilTrue(java.util.function.Supplier<Boolean> condition) {
        return wait.until(d -> condition.get());
    }

    //Ожидание элемента с текстом по совпадению (contains)
    public WebElement visibleWithText(By locator, String text) {
        String needle = text.trim().toLowerCase();
        return wait.until(d -> d.findElements(locator).stream()
                .filter(e -> e.getText().trim().toLowerCase().contains(needle))
                .findFirst()
                .orElse(null));
    }

}


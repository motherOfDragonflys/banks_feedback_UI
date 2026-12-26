package page;

import dropdown.ReviewGrade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class ReviewsPage extends BasePage {

    public ReviewsPage(WebDriver driver) {
        super(driver);
    }

    private static final String APPLIED_BANK_ATTRIBUTE = "data-test-bank";

//Дропдауны фильтров
    //Оценка
    private static final By GRADE_DROPDOWN = By.xpath(
            "//div[./input[@data-test='mobile-filter-grade']]//div[@data-test='dropdown-button']"
    );
    private static final By GRADE_APPLIED = By.xpath(
            "//div[./input[@data-test='mobile-filter-grade']]//span[contains(@class, 'DropDownText')]"
    );
    private static final By GRADE_OPTIONS = By.xpath(
            "//div[./input[@data-test='mobile-filter-grade']]//ul/li");
    //Первый отзыв в списке — его числовая оценка лежит в атрибуте data-test-grade
    private static final By FIRST_RESPONSE = By.xpath(
            "(//div[@data-test='responses__response'])[1]"
    );

    //Отзывы
    private static final By RESPONSE_DROPDOWN = By.xpath(
            "//div[./input[@data-test='mobile-filter-responses']]//div[@data-test='dropdown-button']");
    private static final By RESPONSE_OPTIONS = By.xpath(
            "//div[./input[@data-test='mobile-filter-responses']]//ul");

    //Услуги
    private static final By SERVICES_DROPDOWN = By.xpath(
            "//div[./input[@data-test='mobile-filter-services']]//div[@data-test='dropdown-button']");
    private static final By SERVICES_OPTIONS = By.xpath(
            "//div[./input[@data-test='mobile-filter-services']]//ul"); //3 списка, разобраться

    //Поле фильтра по банку
    //Найти банк
    private static final By SEARCH_BANK_FIELD = By.xpath(
            "//span[@data-test='link-button'][normalize-space()='Найти банк']");
    //Инпут поиска банка
    private static final By SEARCH_BANK_INPUT = By.xpath(
            "//input[@data-test='company-search-input']");
    //Маркер отрисовки выпадающего списка банков
    private static final By SEARCH_OPTION =
            By.xpath("//div[contains(@class,'StyledSelectedItem')]");
    //Примененный банк в отзывах
    private static final String APPLIED_SEARCH_BANK =
            "//div[@data-test='responses__response' and @data-test-bank='%s']";

    //Поиск в списке банка, запись найденного значения в DOM и клик
    public String searchAndSelectBank(String bankName) {
        searchAndTypeBank(bankName);
        //Ищем значение в DOM, соответствующее вводимому bankName, запишем в переменную
        WebElement bankNameForClick = wait.visibleWithText(SEARCH_OPTION, bankName);
        //Запишем то, что нашлось в стринг для дальнейшей проверки
        String bankNameInDOM = bankNameForClick.getText().trim();
        bankNameForClick.click();
        return bankNameInDOM;
    }
    //Получаем имя банка из листа в DOM
    public String waitBankFiltered(String bank) {
        return wait.visible(By.xpath(
                String.format(APPLIED_SEARCH_BANK, bank)
        )).getAttribute(APPLIED_BANK_ATTRIBUTE);
    }

    //Ввод в поиск банка
    public void searchAndTypeBank(String bankName) {
        wait.clickable(SEARCH_BANK_FIELD).click();
        wait.clickable(SEARCH_BANK_INPUT).sendKeys(bankName);
    }

    //Подсказка не появилась для введённого запроса (негативная проверка)
    public boolean isHintAbsent() {
        return wait.isInvisible(SEARCH_OPTION);
    }

    public void selectGrade (ReviewGrade grade) {
        selectDropdownValue(GRADE_DROPDOWN, GRADE_OPTIONS, grade.getLabel());
    }

    public String getGradeAppliedValue (String expectedGrade) {
        return wait.visibleWithText(GRADE_APPLIED, expectedGrade).getText().trim();
    }

    //Ждёт, пока первый отзыв перерисуется под фильтр, и возвращает его оценку
    public String getFirstResponseGradeCode(ReviewGrade grade) {
        String[] code = {""};
        wait.untilTrue(() -> {
            String value = wait.visible(FIRST_RESPONSE).getAttribute("data-test-grade");
            code[0] = value == null ? "" : value;
            return grade.matches(code[0]);
        });
        return code[0];
    }


    public void selectResponse (String response) {
        selectDropdownValue(RESPONSE_DROPDOWN, RESPONSE_OPTIONS,response);
    }

}

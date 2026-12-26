package tests.ui.dropdowns;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import tests.ui.BaseReviewsTest;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class ReviewsBankFilterParameterizedTest extends BaseReviewsTest {

    //что вводим в поиск и как это отражается в имени банка
    private final String searchQuery;
    private final boolean shouldFind;
    //описание кейса, что вводим в поиск и ожидаем ли подсказку
    private final String checkName;

    public ReviewsBankFilterParameterizedTest(String caseDescription, String searchQuery, boolean shouldFind) {
        this.checkName = caseDescription;
        this.searchQuery = searchQuery;
        this.shouldFind = shouldFind;
    }

    @Parameterized.Parameters(name = "{0}")
    public static Collection<Object[]> searchQueries() {
        return Arrays.asList(new Object[][]{
                {"Полное каноническое имя",                   "Альфа-Банк",   true},
                {"Регистр не важен",                          "сбербанк",     true},
                {"Неполный ввод — начало слова",              "альфа",        true},
                {"Лишний пробел в конце, банк не вводится",   "ВТБ ",         false},
                {"Лишний пробел в начале, банк не вводится",  " Альфа-Банк",  false},
                {"Несуществующий банк не вводится",           "Цуанхэ-БанкЪ", false}
        });
    }

    @Test
    public void filterByBankApplied() {
        if (shouldFind) {
            String bank = reviewsPage.searchAndSelectBank(searchQuery);
            String actualBank = reviewsPage.waitBankFiltered(bank);

            assertEquals(
                    checkName + ": фильтр не применился к банку " + bank, // <<-message
                    bank, actualBank);
        } else {
            reviewsPage.searchAndTypeBank(searchQuery);
            assertTrue(
                    checkName + ": подсказка появилась для запроса «" + searchQuery + "»",
                    reviewsPage.isHintAbsent());
        }
    }
}

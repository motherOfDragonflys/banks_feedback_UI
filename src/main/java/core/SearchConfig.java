package core;

public final class SearchConfig {

    //Базовый URL тестируемого сайта
    private static final String FEEDBACK_URL = "https://www.banki.ru/services/responses/list/";

    //Стандартный таймаут ожиданий, секунды
    private static final long DEFAULT_TIMEOUT = 10;

    private SearchConfig() {
        //утилитный класс — запрещаем создание экземпляров
    }

    public static String getFeedbackUrl() {
        return FEEDBACK_URL;
    }

    public static long getDefaultTimeout() {
        return DEFAULT_TIMEOUT;
    }
}

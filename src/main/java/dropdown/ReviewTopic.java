package dropdown;

/** Фильтр «Услуги». */
public enum ReviewTopic implements DropdownOption{
    ALL_SERVICES("Все"),

    // Раздел "Физическое лицо" - PHYS
    DEBIT_CARD_PHYS("Дебетовая карта"),
    CREDIT_CARD_PHYS("Кредитная карта"),
    MORTGAGE_PHYS("Ипотека"),
    AUTO_CREDIT_PHYS("Автокредит"),
    CONSUMER_CREDIT_PHYS("Потребительский кредит"),
    RESTRUCTURE_PHYS("Реструктуризация / рефинансирование"),
    CONTRIBUTION_PHYS("Вклад"),
    MONEY_TRANS_PHYS("Денежный перевод"),
    CURRENCY_EXCHANGE_PHYS("Обмен валюты"),
    REMOTE_SERVICE_PHYS("Дистанционное обслуживание физических лиц"),
    OTHER_PHYS("Другое(физ. лица)"),
    MOBILE_PHYS("Мобильное приложение"),
    SERVICE_PHYS("Обслуживание физических лиц"),

    // Раздел "Юридисеское лицо" - LEG
    CASH_SERVICES_LEG("Расчетно-кассовое обслуживание"),
    ACQUIRING_LEG("Эквайринг"),
    SALARY_LEG("Зарплатный проект"),
    DEPOSIT_LEG("Депозит"),
    BUSINESS_LENDING_LEG("Кредитование бизнеса"),
    BANK_GUARANTEE_LEG("Банковская гарантия"),
    LEASING_LEG("Лизинг"),
    OTHER_LEG("Другое"),
    REMOTE_SERVICE_LEG("Дистанционное обслуживание юридических лиц"),
    MOBILE_LEG("Бизнес мобильное приложение"),
    SERVICE_LEG("Обслуживание юридических лиц");

    private final String label;

    ReviewTopic(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }
}

package dropdown;

/** Фильтр «Отзывы». */
public enum ReviewType implements DropdownOption {
    ALL_FEEDBACK("Все отзывы"),
    IS_BANKS_ANSWER_FEEDBACK("С ответом банка"),
    SOLVED_PROBLEM_FEEDBACK("С решением проблемы"),
    VERIFIED_FEEDBACK("Проверенные");

    private final String label;

    ReviewType(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }
}


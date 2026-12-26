package dropdown;

/** Фильтр «Оценка». */
public enum ReviewGrade implements DropdownOption {

    ANY_GRADE("Любая оценка"),
    NO_GRADE("Без оценки"),
    POSITIVE_GRADE("Положительные отзывы"),
    NEGATIVE_GRADE("Негативные отзывы"),
    GRADE_1("1"),
    GRADE_2("2"),
    GRADE_3("3"),
    GRADE_4("4"),
    GRADE_5("5");

    private final String label;

    ReviewGrade(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }
}

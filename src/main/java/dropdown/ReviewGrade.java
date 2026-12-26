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

    public boolean matches(String code) {
        switch (this) {
            case ANY_GRADE:      return true;
            case NO_GRADE:       return code.isEmpty();
            case POSITIVE_GRADE: return code.equals("4") || code.equals("5");
            case NEGATIVE_GRADE: return code.equals("1") || code.equals("2");
            default:             return code.equals(label);
        }
    }

    @Override
    public String getLabel() {
        return label;
    }
}

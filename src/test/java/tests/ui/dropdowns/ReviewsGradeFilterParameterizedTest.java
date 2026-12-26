package tests.ui.dropdowns;

import dropdown.ReviewGrade;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import tests.ui.BaseReviewsTest;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

@RunWith(Parameterized.class)
public class ReviewsGradeFilterParameterizedTest extends BaseReviewsTest {

    public ReviewsGradeFilterParameterizedTest(ReviewGrade grade) {
        this.grade = grade;
    }
    private final ReviewGrade grade;

    @Parameterized.Parameters(name = "применение оценки \"{0}\"")
    public static Collection<Object[]> data () {
        return Arrays.stream(ReviewGrade.values())
                .map(g -> new Object[]{g})
                .collect(Collectors.toList());
    }

    @Test
    public void clickableGrade() {
        reviewsPage.selectGrade(grade);

        assertThat(reviewsPage.getGradeAppliedValue(grade.getLabel()))
                .as("Фильтр не применился для оценки \"%s\"", grade.getLabel())
                .isEqualTo(grade.getLabel());
    }

    @Test
    public void acceptGradeInFeedBack() {
        reviewsPage.selectGrade(grade);

        String actualCode = reviewsPage.getFirstResponseGradeCode(grade);
        assertThat(grade.matches(actualCode))
                .as("Первый отзыв не соответствует фильтру \"%s\": его оценка — \"%s\"",
                        grade.getLabel(), actualCode)
                .isTrue();
    }

}

package r5a08_findmyword;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WordTest {
    @Test
    public void should_check_one_incorrect_letter(){
        // Arrange
        Word word = new Word("E"); // Le mot a déviner fait une lettre

        // Act
        Score score = word.guess("B");
        assertFirstLetterIsIncorrect(score);
    }

    private void assertFirstLetterIsIncorrect(Score score) {
        Letter actual = score.letter(0);
        Letter expected = Letter.INCORRECT;

        // Assert
        Assertions.assertEquals(actual, expected);
    }

    @Test
    public void should_check_one_correct_letter(){
        // Arrange
        Word word = new Word("E"); // Le mot a déviner fait une lettre

        // Act

        Score score = word.guess("E");
        assertFirstLetterIsCorrect(score);
    }

    private void assertFirstLetterIsCorrect(Score score) {
        Letter actual = score.letter(0);
        Letter expected = Letter.CORRECT;

        // Assert
        Assertions.assertEquals(actual, expected);
    }
}
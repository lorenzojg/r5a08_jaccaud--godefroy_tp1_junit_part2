package r5a08_findmyword;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WordTest {

    @Test
    public void should_check_one_incorrect_letter(){
        // Arrange
        Word word = new Word("E"); // Le mot à deviner fait une lettre

        // Act
        Score currentScore = word.guess("B"); // tentative du joueur
        Letter actual = currentScore.letter(0);
        Letter expected = Letter.INCORRECT;

        // Assert
        Assertions.assertEquals(actual,expected);

    }

    @Test
    public void should_check_one_correct_letter(){
        // Arrange
        Word word = new Word ("E");

        // Act
        Score currentScore = word.guess("E");
        Letter actual = currentScore.letter(0);
        Letter expected = Letter.CORRECT;

        // Assert
        Assertions.assertEquals(actual,expected);
    }
}

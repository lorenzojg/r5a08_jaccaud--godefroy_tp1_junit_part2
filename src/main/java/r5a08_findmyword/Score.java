package r5a08_findmyword;

public class Score {

    private final String correct;
    private Letter result = Letter.INCORRECT;
    private int position = 0;

    public Score(String correct) {
        this.correct=correct;
    }

    public Letter letter(int i) {
        return result;
    }

    public void assess(String attempt) {
        if (isCorrectLetter(this.position, attempt)){
            result = Letter.CORRECT;
        }
    }

    private boolean isCorrectLetter(int position, String attempt) {
        return this.correct.charAt(position) == attempt.charAt(position);
    }
}
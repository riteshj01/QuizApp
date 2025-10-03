import java.util.List;
import java.util.ArrayList;

public class Question {
    private String text;
    private List<String> options;
    private int correctAnswerIndex;  // 0-based index of the correct option

    // Constructor
    public Question(String text, List<String> options, int correctAnswerIndex) {
        this.text = text;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    // Getters
    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    // Method to check if a user's answer is correct
    public boolean isCorrect(int userAnswer) {
        return userAnswer == correctAnswerIndex;
    }
}
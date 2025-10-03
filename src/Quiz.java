import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {
    private List<Question> questions;
    private int score;

    // Constructor to initialize with questions
    public Quiz() {
        this.questions = new ArrayList<>();
        this.score = 0;
        loadQuestions();  // Load sample questions
    }

    // Load sample questions (you can add more here)
    private void loadQuestions() {
        // Question 1
        List<String> options1 = new ArrayList<>();
        options1.add("int");
        options1.add("String");
        options1.add("boolean");
        options1.add("char");
        questions.add(new Question(
                "What is the default value of an int variable in Java?",
                options1,
                0  // Correct: int (0)
        ));

        // Question 2
        List<String> options2 = new ArrayList<>();
        options2.add("public static void main(String[] args)");
        options2.add("static public void main(String args[])");
        options2.add("public void main(String[] args)");
        options2.add("static void main(String[] args)");
        questions.add(new Question(
                "Which of the following is a correct main method signature in Java?",
                options2,
                0  // Correct: public static void main(String[] args) (0)
        ));

        // Question 3
        List<String> options3 = new ArrayList<>();
        options3.add("ArrayList");
        options3.add("HashMap");
        options3.add("LinkedList");
        options3.add("All of the above");
        questions.add(new Question(
                "Which of the following implements the List interface in Java?",
                options3,
                3  // Correct: All of the above (3)
        ));

        // Question 4
        List<String> options4 = new ArrayList<>();
        options4.add("extends");
        options4.add("implements");
        options4.add("inherits");
        options4.add("derives");
        questions.add(new Question(
                "Which keyword is used for inheritance in Java classes?",
                options4,
                0  // Correct: extends (0)
        ));

        // Question 5
        List<String> options5 = new ArrayList<>();
        options5.add("finally");
        options5.add("catch");
        options5.add("throw");
        options5.add("try");
        questions.add(new Question(
                "Which block is always executed in a try-catch-finally structure, regardless of exceptions?",
                options5,
                0  // Correct: finally (0)
        ));
    }

    // Run the quiz
    public void runQuiz(Scanner scanner) {
        System.out.println("Welcome to the Java Basics Quiz!");
        System.out.println("There are " + questions.size() + " questions. Choose the correct option (1-4).\n");

        score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.getText());
            for (int j = 0; j < q.getOptions().size(); j++) {
                System.out.println((j + 1) + ". " + q.getOptions().get(j));
            }

            // Accept user answer
            int userAnswer = -1;
            while (userAnswer < 1 || userAnswer > 4) {
                System.out.print("Your answer (1-4): ");
                try {
                    userAnswer = Integer.parseInt(scanner.nextLine());
                    if (userAnswer < 1 || userAnswer > 4) {
                        System.out.println("Please enter a number between 1 and 4.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    userAnswer = -1;
                }
            }

            // Check and update score
            if (q.isCorrect(userAnswer - 1)) {  // Convert to 0-based index
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Incorrect. The correct answer is " + (q.getCorrectAnswerIndex() + 1) + ".\n");
            }
        }

        displayResults();
    }

    // Display final score
    private void displayResults() {
        double percentage = (double) score / questions.size() * 100;
        System.out.println("=== Quiz Results ===");
        System.out.println("Your score: " + score + " out of " + questions.size());
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");

        if (percentage >= 80) {
            System.out.println("Excellent! You're a Java pro.");
        } else if (percentage >= 60) {
            System.out.println("Good job! Keep practicing.");
        } else {
            System.out.println("Better luck next time. Study more!");
        }
    }

    // Getter for score (if needed externally)
    public int getScore() {
        return score;
    }
}
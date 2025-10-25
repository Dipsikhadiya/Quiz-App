import java.util.*;

class Question {
    private String questionText;
    private String[] options;
    private int correctAnswerIndex; // 0-based index

    public Question(String questionText, String[] options, int correctAnswerIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public boolean isCorrect(int choice) {
        return choice == correctAnswerIndex;
    }

    public String getCorrectAnswerText() {
        return options[correctAnswerIndex];
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions = new ArrayList<>();

        // Add Questions (correctAnswerIndex is 0-based)
        questions.add(new Question(
            "What is the capital of Japan?",
            new String[]{"Beijing", "Seoul", "Tokyo", "Bangkok"},
            2 // Tokyo -> index 2
        ));

        questions.add(new Question(
            "Which data type is used to store text in Java?",
            new String[]{"int", "String", "char", "float"},
            1 // String -> index 1
        ));

        questions.add(new Question(
            "Who invented Java Programming?",
            new String[]{"Dennis Ritchie", "Bjarne Stroustrup", "James Gosling", "Guido van Rossum"},
            2 // James Gosling -> index 2
        ));

        questions.add(new Question(
            "Which keyword is used to define a class in Java?",
            new String[]{"define", "class", "struct", "object"},
            1 // class -> index 1
        ));

        questions.add(new Question(
            "Which company owns Java today?",
            new String[]{"Oracle", "Microsoft", "Sun Microsystems", "IBM"},
            0 // Oracle -> index 0
        ));

        // Start Quiz
        int score = 0;
        System.out.println("====================================");
        System.out.println("        🧠 Welcome to Java Quiz!");
        System.out.println("====================================\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("Q" + (i + 1) + ". " + q.getQuestionText());

            // print options numbered 1..n
            String[] opts = q.getOptions();
            for (int j = 0; j < opts.length; j++) {
                System.out.println((j + 1) + ") " + opts[j]);
            }

            int answer = -1;
            while (true) {
                System.out.print("Enter your answer (1-" + opts.length + "): ");
                try {
                    answer = sc.nextInt();
                    if (answer >= 1 && answer <= opts.length) {
                        break;
                    } else {
                        System.out.println("Please enter a number between 1 and " + opts.length + ".");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next(); // clear bad token
                }
            }

            // convert to 0-based
            if (q.isCorrect(answer - 1)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + (q.getCorrectAnswerText()) + "\n");
            }
        }

        // Final Score summary
        System.out.println("====================================");
        System.out.println("🎯 Quiz Completed!");
        System.out.println("Your Score: " + score + "/" + questions.size());
        double percentage = ((double) score / questions.size()) * 100;
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");

        if (percentage >= 80)
            System.out.println("🌟 Excellent!");
        else if (percentage >= 50)
            System.out.println("👍 Good Try!");
        else
            System.out.println("📚 Keep Practicing!");
        
        System.out.println("====================================");
        sc.close();
    }
}

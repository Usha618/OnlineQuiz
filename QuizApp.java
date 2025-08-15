import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {
        List<Question> questions = Arrays.asList(
            new Question("Which of these is NOT a Java feature?",
                    new String[]{"Object-Oriented", "Platform-Independent", "Pointer Arithmetic", "Robust"}, 3),
            new Question("Which keyword is used to inherit a class in Java?",
                    new String[]{"this", "super", "extends", "implements"}, 3),
            new Question("Which of the following is the default value of a boolean variable?",
                    new String[]{"true", "false", "null", "0"}, 2),
            new Question("Which method is the entry point for any Java program?",
                    new String[]{"start()", "main()", "run()", "execute()"}, 2),
            new Question("Which Java collection does NOT allow duplicate elements?",
                    new String[]{"List", "Set", "Map", "Queue"}, 2),
            new Question("Which keyword is used to prevent method overriding?",
                    new String[]{"static", "const", "final", "private"}, 3),
            new Question("Which package contains the Scanner class?",
                    new String[]{"java.util", "java.io", "java.net", "java.lang"}, 1),
            new Question("Which operator is used for object reference comparison?",
                    new String[]{"==", "equals()", "!=", "<>"}, 1),
            new Question("Which concept is achieved by method overloading?",
                    new String[]{"Abstraction", "Encapsulation", "Polymorphism", "Inheritance"}, 3),
            new Question("Which keyword is used to create an object in Java?",
                    new String[]{"class", "new", "create", "object"}, 2)
        );

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("===== Welcome to the Java Quiz App  =====");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.question);

            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Your answer (1-" + q.options.length + "): ");
            int answer;
            try {
                answer = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Answer counted as wrong.");
                sc.next(); 
                continue;
            }

            if (answer == q.correctOption) {
                System.out.println(" Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.options[q.correctOption - 1]);
            }
        }


        System.out.println("\n===== Quiz Finished! =====");
        System.out.println("Your Final Score: " + score + "/" + questions.size());

        if (score == questions.size()) {
            System.out.println(" Perfect Score! You’re a Java Master!");
        } else if (score >= questions.size() / 2) {
            System.out.println(" Good job! Keep practicing.");
        } else {
            System.out.println(" You need more practice. Keep learning!");
        }

        sc.close();
    }
}

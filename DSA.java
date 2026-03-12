import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Question {
    String text;
    String difficulty;

    Question(String text, String difficulty) {
        this.text = text;
        this.difficulty = difficulty;
    }

    @Override
    public String toString() {
        return text + " (" + difficulty + ")";
    }
}

public class SmartAssessmentSystem {
    static Scanner sc = new Scanner(System.in);

    // DSA: HashMap for storing users
    static HashMap<String, String> users = new HashMap<>();

    // DSA: ArrayList for storing questions
    static ArrayList<Question> questions = new ArrayList<>();

    static String loggedInUser = null;

    public static void main(String[] args) {
        loadQuestions();
        mainMenu();
    }

    static void loadQuestions() {
        questions.add(new Question("What is AI?", "easy"));
        questions.add(new Question("Explain Machine Learning.", "medium"));
        questions.add(new Question("Explain backpropagation in neural networks.", "hard"));
        questions.add(new Question("Define Algorithm.", "easy"));
        questions.add(new Question("Explain Overfitting.", "medium"));
        questions.add(new Question("What is Gradient Descent?", "hard"));
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\n===== Smart Assessment System =====");
            System.out.println("1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    signup();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Exiting system...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void signup() {
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (users.containsKey(email)) {
            System.out.println("User already exists!");
            return;
        }

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        users.put(email, password);
        System.out.println("Signup successful!");
    }

    static void login() {
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (users.containsKey(email) && users.get(email).equals(password)) {
            loggedInUser = email;
            System.out.println("Login successful!");
            dashboard();
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    static void dashboard() {
        while (loggedInUser != null) {
            System.out.println("\n===== Dashboard =====");
            System.out.println("Welcome, " + loggedInUser);
            System.out.println("1. View All Questions");
            System.out.println("2. Filter Questions by Difficulty");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    showAllQuestions();
                    break;
                case 2:
                    filterQuestions();
                    break;
                case 3:
                    logout();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void showAllQuestions() {
        System.out.println("\n===== All Questions =====");
        for (int i = 0; i < questions.size(); i++) {
            System.out.println((i + 1) + ". " + questions.get(i));
        }
    }

    static void filterQuestions() {
        System.out.print("Enter difficulty (easy / medium / hard): ");
        String filter = sc.nextLine().toLowerCase();

        System.out.println("\n===== Filtered Questions =====");
        boolean found = false;

        for (Question q : questions) {
            if (q.difficulty.equalsIgnoreCase(filter)) {
                System.out.println(q);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No questions found for this difficulty.");
        }
    }

    static void logout() {
        loggedInUser = null;
        System.out.println("Logged out successfully!");
    }
}
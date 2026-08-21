import dao.AttemptDAO;
import dao.QuestionDAO;
import dao.QuizDAO;
import dao.RequestDAO;
import dao.UserDAO;
import model.Question;
import model.Quiz;
import model.User;
import service.AuthService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final AuthService authService = new AuthService();
    private static final UserDAO userDAO = new UserDAO();
    private static final QuizDAO quizDAO = new QuizDAO();
    private static final QuestionDAO questionDAO = new QuestionDAO();
    private static final RequestDAO requestDAO = new RequestDAO();
    private static final AttemptDAO attemptDAO = new AttemptDAO();

    public static void main(String[] args) {

        while (true) {

            System.out.println();
            System.out.println("======================================");
            System.out.println("          QUIZ APPLICATION");
            System.out.println("======================================");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.println("======================================");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    register();
                    break;

                case 3:
                    System.out.println("Thank you for using Quiz Application!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // =========================================================
    // REGISTER
    // =========================================================

    private static void register() {

        System.out.println();
        System.out.println("========== REGISTER ==========");

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Confirm Password: ");
        String confirmPassword = scanner.nextLine();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            System.out.println("Passwords do not match.");
            return;
        }

        User user = new User();

        user.name = name;
        user.email = email;
        user.password = password;
        user.role = "USER";

        try {

            userDAO.register(user);

            System.out.println();
            System.out.println("Registration successful!");
            System.out.println("You can now login.");

        } catch (Exception e) {

            System.out.println();
            System.out.println("Registration failed.");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    // =========================================================
    // LOGIN
    // =========================================================

    private static void login() {

        System.out.println();
        System.out.println("========== LOGIN ==========");

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        try {

            User user = authService.login(email, password);

            if (user == null) {
                System.out.println("Invalid email or password.");
                return;
            }

            System.out.println();
            System.out.println("Login successful!");
            System.out.println("Welcome, " + user.name);

            if ("ADMIN".equalsIgnoreCase(user.role)) {
                adminMenu(user);
            } else {
                userMenu(user);
            }

        } catch (Exception e) {

            System.out.println("Login error: " + e.getMessage());
        }
    }

    // =========================================================
    // ADMIN MENU
    // =========================================================

    private static void adminMenu(User admin) {

        while (true) {

            System.out.println();
            System.out.println("======================================");
            System.out.println("             ADMIN MENU");
            System.out.println("======================================");
            System.out.println("1. View Quizzes");
            System.out.println("2. Create Quiz");
            System.out.println("3. Add Question");
            System.out.println("4. Delete Question");
            System.out.println("5. Delete Quiz");
            System.out.println("6. View Pending Requests");
            System.out.println("7. Approve Request");
            System.out.println("8. View Leaderboard");
            System.out.println("9. Logout");
            System.out.println("======================================");

            int choice = readInt("Enter choice: ");

            try {

                switch (choice) {

                    case 1:
                        viewQuizzes();
                        break;

                    case 2:
                        createQuiz(admin);
                        break;

                    case 3:
                        addQuestion();
                        break;

                    case 4:
                        deleteQuestion();
                        break;

                    case 5:
                        deleteQuiz();
                        break;

                    case 6:
                        requestDAO.viewRequests();
                        break;

                    case 7:
                        approveRequest();
                        break;

                    case 8:
                        viewLeaderboard();
                        break;

                    case 9:
                        System.out.println("Logged out successfully.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {

                System.out.println();
                System.out.println("Operation failed.");
                System.out.println("Reason: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // USER MENU
    // =========================================================

    private static void userMenu(User user) {

        while (true) {

            System.out.println();
            System.out.println("======================================");
            System.out.println("              USER MENU");
            System.out.println("======================================");
            System.out.println("1. View Quizzes");
            System.out.println("2. Request Quiz Access");
            System.out.println("3. Start Quiz");
            System.out.println("4. View My Attempts");
            System.out.println("5. View Leaderboard");
            System.out.println("6. Logout");
            System.out.println("======================================");

            int choice = readInt("Enter choice: ");

            try {

                switch (choice) {

                    case 1:
                        viewQuizzes();
                        break;

                    case 2:
                        requestQuiz(user);
                        break;

                    case 3:
                        startQuiz(user);
                        break;

                    case 4:
                        attemptDAO.viewAttempts(user.id);
                        break;

                    case 5:
                        viewLeaderboard();
                        break;

                    case 6:
                        System.out.println("Logged out successfully.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {

                System.out.println();
                System.out.println("Operation failed.");
                System.out.println("Reason: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // VIEW QUIZZES
    // =========================================================

    private static void viewQuizzes() throws Exception {

        System.out.println();
        System.out.println("========== AVAILABLE QUIZZES ==========");

        quizDAO.viewQuizzes();
    }

    // =========================================================
    // CREATE QUIZ
    // =========================================================

    private static void createQuiz(User admin) throws Exception {

        System.out.println();
        System.out.println("========== CREATE QUIZ ==========");

        System.out.print("Quiz name: ");
        String name = scanner.nextLine().trim();

        int timeLimit = readInt("Time limit in minutes: ");

        if (name.isEmpty()) {
            System.out.println("Quiz name cannot be empty.");
            return;
        }

        if (timeLimit <= 0) {
            System.out.println("Time limit must be greater than 0.");
            return;
        }

        quizDAO.createQuiz(name, admin.id, timeLimit);

        System.out.println("Quiz created successfully.");
    }

    // =========================================================
    // ADD QUESTION
    // =========================================================

    private static void addQuestion() throws Exception {

        System.out.println();
        System.out.println("========== ADD QUESTION ==========");

        int quizId = readInt("Quiz ID: ");

        System.out.print("Question: ");
        String text = scanner.nextLine();

        System.out.print("Option A: ");
        String a = scanner.nextLine();

        System.out.print("Option B: ");
        String b = scanner.nextLine();

        System.out.print("Option C: ");
        String c = scanner.nextLine();

        System.out.print("Option D: ");
        String d = scanner.nextLine();

        System.out.print("Correct option (A/B/C/D): ");
        String correct = scanner.nextLine().trim().toUpperCase();

        if (!correct.equals("A")
                && !correct.equals("B")
                && !correct.equals("C")
                && !correct.equals("D")) {

            System.out.println("Correct option must be A, B, C or D.");
            return;
        }

        System.out.print("Explanation: ");
        String explanation = scanner.nextLine();

        Question question = new Question();

        question.text = text;
        question.a = a;
        question.b = b;
        question.c = c;
        question.d = d;
        question.correct = correct;
        question.explanation = explanation;

        questionDAO.addQuestion(quizId, question);
    }

    // =========================================================
    // DELETE QUESTION
    // =========================================================

    private static void deleteQuestion() throws Exception {

        System.out.println();
        System.out.println("========== DELETE QUESTION ==========");

        int questionId = readInt("Question ID: ");

        questionDAO.deleteQuestion(questionId);
    }

    // =========================================================
    // DELETE QUIZ
    // =========================================================

    private static void deleteQuiz() throws Exception {

        System.out.println();
        System.out.println("========== DELETE QUIZ ==========");

        int quizId = readInt("Quiz ID: ");

        System.out.print("Are you sure? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {

            quizDAO.deleteQuiz(quizId);

        } else {

            System.out.println("Delete cancelled.");
        }
    }

    // =========================================================
    // REQUEST QUIZ
    // =========================================================

    private static void requestQuiz(User user) throws Exception {

        System.out.println();
        System.out.println("========== REQUEST QUIZ ==========");

        int quizId = readInt("Quiz ID: ");

        if (requestDAO.isApproved(user.id, quizId)) {

            System.out.println("You already have access to this quiz.");
            return;
        }

        if (requestDAO.hasPendingRequest(user.id, quizId)) {

            System.out.println("Your request is already pending.");
            return;
        }

        requestDAO.requestQuiz(user.id, quizId);
    }

    // =========================================================
    // APPROVE REQUEST
    // =========================================================

    private static void approveRequest() throws Exception {

        System.out.println();
        System.out.println("========== APPROVE REQUEST ==========");

        requestDAO.viewRequests();

        int requestId = readInt("Enter Request ID to approve: ");

        requestDAO.approveRequest(requestId);
    }

    // =========================================================
    // START QUIZ
    // =========================================================

    private static void startQuiz(User user) throws Exception {

        System.out.println();
        System.out.println("========== START QUIZ ==========");

        int quizId = readInt("Quiz ID: ");

        if (!requestDAO.isApproved(user.id, quizId)) {

            System.out.println();
            System.out.println("You do not have access to this quiz.");
            System.out.println("First request access and wait for admin approval.");

            return;
        }

        List<Question> questions =
                questionDAO.getQuestionsByQuiz(quizId);

        if (questions.isEmpty()) {

            System.out.println("This quiz has no questions.");
            return;
        }

        int timeLimit = quizDAO.getQuizTime(quizId);

        System.out.println();
        System.out.println("Quiz started!");
        System.out.println("Time limit: " + timeLimit + " minutes");
        System.out.println("Total questions: " + questions.size());
        System.out.println();

        int score = 0;
        int questionNumber = 1;

        for (Question q : questions) {

            System.out.println("--------------------------------------");
            System.out.println("Question " + questionNumber);
            System.out.println("--------------------------------------");

            System.out.println(q.text);
            System.out.println("A. " + q.a);
            System.out.println("B. " + q.b);
            System.out.println("C. " + q.c);
            System.out.println("D. " + q.d);

            System.out.print("Your answer: ");

            String answer =
                    scanner.nextLine().trim().toUpperCase();

            if (answer.equals(q.correct)) {

                System.out.println("Correct!");
                score++;

            } else {

                System.out.println("Wrong.");
                System.out.println("Correct answer: " + q.correct);

                if (q.explanation != null
                        && !q.explanation.isEmpty()) {

                    System.out.println(
                            "Explanation: " + q.explanation
                    );
                }
            }

            questionNumber++;
        }

        System.out.println();
        System.out.println("======================================");
        System.out.println("             QUIZ RESULT");
        System.out.println("======================================");
        System.out.println("Total Questions : " + questions.size());
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (questions.size() - score));
        System.out.println("Score            : " + score);
        System.out.println("======================================");

        attemptDAO.saveAttempt(user.id, quizId, score);

        System.out.println("Attempt saved successfully.");
    }

    // =========================================================
    // LEADERBOARD
    // =========================================================

    private static void viewLeaderboard() throws Exception {

        System.out.println();
        System.out.println("========== LEADERBOARD ==========");

        int quizId = readInt("Quiz ID: ");

        attemptDAO.viewLeaderboard(quizId);
    }

    // =========================================================
    // READ INTEGER
    // =========================================================

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}
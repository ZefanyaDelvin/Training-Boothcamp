package Java1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main4 {

    private Scanner scan = new Scanner(System.in);
    private ArrayList<User> users = new ArrayList<>();

    private boolean isRegistered() {
        return !users.isEmpty();
    }

    private void homePage() {
        int choose;

        do {
            System.out.println("===================================");
            System.out.println("Welcome to the Menu");
            System.out.println("===================================");
            System.out.println("1. Login");
            System.out.println("2. View Plafond");
            System.out.println("3. Register");
            System.out.println("4. Exit");
            System.out.print(">> ");

            choose = scan.nextInt();
            scan.nextLine(); // consume newline

            switch (choose) {
                case 1:
                    login();
                    break;
                case 2:
                    viewPlafond();
                    break;
                case 3:
                    register();
                    break;
                case 4:
                    System.out.println("Thank you.");
                    break;
                default:
                    System.out.println("Invalid menu.");
            }

            System.out.println();

        } while (choose != 4);
    }

    private void login() {
        System.out.println("================================");
        System.out.println("Login");
        System.out.println("================================");

        if (!isRegistered()) {
            System.out.println("No registered users. Please register first.");
            return;
        }

        System.out.print("Username : ");
        String username = scan.nextLine();

        System.out.print("Password : ");
        String password = scan.nextLine();

        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                System.out.println("Login Success!");
                return;
            }
        }

        System.out.println("Username or password is incorrect.");
    }

    private void viewPlafond() {
        System.out.println("================================");
        System.out.println("View Plafond");
        System.out.println("================================");

        System.out.println("Available Plafonds:");
        System.out.println("- Rp 5.000.000");
        System.out.println("- Rp 10.000.000");
        System.out.println("- Rp 20.000.000");
    }

    private void register() {
        System.out.println("================================");
        System.out.println("Register");
        System.out.println("================================");

        System.out.print("Username: ");
        String username = scan.nextLine();

        System.out.print("Password: ");
        String password = scan.nextLine();

        users.add(new User(username, password));

        System.out.println("Registration complete, thank you!");
    }

    public static void main(String[] args) {
        Main4 app = new Main4();
        app.homePage();
    }
}
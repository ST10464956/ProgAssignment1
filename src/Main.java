import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            //register//
            System.out.println("Enter a username: ");
            String UserName = scanner.nextLine();

            System.out.println("Enter a password:");
            String Password = scanner.nextLine();

            System.out.println("Enter your Phone Number: ");
            String PhoneNumber = scanner.nextLine();

            login user1 = new login(UserName, Password, PhoneNumber);
            user1.registerUser(UserName, Password,PhoneNumber);

            //login//
            user1 .loginUser(UserName, Password);
            final String User = UserName;
            final String CORRECT_PASSWORD = Password;

            System.out.println("Enter your username: ");
            String inputUsername = scanner.nextLine();

            System.out.println("Enter your password: ");
            String inputPassword = scanner.nextLine();

            if (inputUsername.equals(User) && inputPassword.equals(CORRECT_PASSWORD)) {
                System.out.println("You have successfully logged in");
            } else {
                System.out.println("Your username or password is incorrect");
            }
            scanner .close();
        }
    }
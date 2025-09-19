import java.net.PasswordAuthentication;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class login {
    public String UserName;
    public String Password;
    public String PhoneNumber;

   login(String UserName, String Password, String PhoneNumber) {
    this.UserName =UserName;
    this.Password =Password;
    this.PhoneNumber =PhoneNumber;
    }

        public String getUserName() {
            return UserName;
        }

        public String getPassword() {
            return Password;
        }

        public String getPhoneNumber() {
            return PhoneNumber;
        }

        public Boolean CheckUserName(String UserName) {
            return UserName.contains("_") && UserName.length() <= 5;
        }

        public Boolean CheckPasswordComplexity(String Password) {
            return Password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$");
        }

    public boolean isValidPhoneNumber(String phoneNumber) {
        // Validates South African phone numbers: starts with +27 or 0, followed by 9 digits
        return phoneNumber != null && phoneNumber.matches("^(\\+27|0)\\d{10}$");
    }

        //register method//
        public void registerUser(String UserName, String Password, String PhoneNumber) {
            boolean validUsername = CheckUserName(UserName);
            boolean validPassword = CheckPasswordComplexity(Password);
            boolean validPhone = isValidPhoneNumber(PhoneNumber);

            if (validUsername && validPassword && validPhone) {
                System.out.println("You have been successfully registered");
            } else {
                if (!validUsername) {
                    System.out.println("Username must contain '_' and be at most 5 characters long.");
                }
                if (!validPassword) {
                    System.out.println("Password must be at least 8 characters, include an uppercase letter, a number, and a special character.");
                }
                if (!validPhone) {
                    System.out.println("Phone number must start with '+27' or '0' and be followed by 9 digits.");
                }
            }
        }

        //login method//
        public void loginUser(String UserName, String Password){
            if (UserName.equals(getUserName()) && Password.equals(getPassword() )) {
                 System.out.println("You have successfully logged in");
            }else {
                  System.out.println("Your username or password is incorrect");
       }
   }
}







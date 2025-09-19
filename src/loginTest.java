import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class loginTest {

    private login user;

    @BeforeEach
    public void setUp() {
        user = new login("user_1", "Valid1@", "+270123456789");
    }

    @Test
    public void testValidUsername() {
        assertTrue(user.CheckUserName("user_"));
    }

    @Test
    public void testInvalidUsername() {
        assertFalse(user.CheckUserName("user123"));
    }

    @Test
    public void testValidPassword() {
        assertTrue(user.CheckPasswordComplexity("Valid1@Password"));
    }

    @Test
    public void testInvalidPassword() {
        assertFalse(user.CheckPasswordComplexity("invalid"));
    }

    @Test
    public void testValidPhoneNumber() {
        assertTrue(user.isValidPhoneNumber("+270123456789"));
    }

    @Test
    public void testInvalidPhoneNumber() {
        assertFalse(user.isValidPhoneNumber("123456789"));
    }

    @Test
    public void testRegisterUserValidDetails() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        user.registerUser("user_", "Valid1@", "+270123456789");
        assertTrue(outContent.toString().contains("You have been successfully registered"));
    }

    @Test
    public void testRegisterUserInvalidUsername() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        user.registerUser("user123", "Valid1@", "+270123456789");
        assertTrue(outContent.toString().contains("Username must contain '_' and be at most 5 characters long."));
    }

    @Test
    public void testRegisterUserInvalidPassword() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        user.registerUser("user_", "short", "+270123456789");
        assertTrue(outContent.toString().contains("Password must be at least 8 characters, include an uppercase letter, a number, and a special character."));
    }

    @Test
    public void testRegisterUserInvalidPhone() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        user.registerUser("user_", "Valid1@", "123");
        assertTrue(outContent.toString().contains("Phone number must start with '+27' or '0' and be followed by 9 digits."));
    }

    @Test
    public void testLoginValidCredentials() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        user.loginUser("user_1", "Valid1@");
        assertTrue(outContent.toString().contains("You have successfully logged in"));
    }

    @Test
    public void testLoginInvalidCredentials() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        user.loginUser("wrong_user", "wrongPassword");
        assertTrue(outContent.toString().contains("Your username or password is incorrect"));
    }
}
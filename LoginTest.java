public import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginTest {

    private Login login;

    // This runs before each test, creating a fresh Login object
    @BeforeEach
    void setUp() {
        login = new Login();
    }

    @Test
    void testCheckUserNameCorrectlyFormatted() {
        assertTrue(login.checkUserName("k_ell"));
    }

    @Test
    void testCheckUserNameIncorrectlyFormatted() {
        assertFalse(login.checkUserName("kell!!!!"));
    }

    @Test
    void testCheckPasswordComplexityValid() {
        assertTrue(login.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    void testCheckPasswordComplexityInvalid() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    void testCheckCellPhoneNumberValid() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    void testCheckCellPhoneNumberInvalid() {
        assertFalse(login.checkCellPhoneNumber("08966553"));
    }

    @Test
    void testLoginUserSuccessful() {
        // First, register a user with valid details
        login.registerUser("u_ser", "Pass123!", "+27123456789");
        // Then test login with the same details
        assertTrue(login.loginUser("u_ser", "Pass123!"));
    }

    @Test
    void testLoginUserFailed() {
        // Register a user
        login.registerUser("u_ser", "Pass123!", "+27123456789");
        // Try to login with wrong password
        assertFalse(login.loginUser("u_ser", "WrongPass!"));
    }

    @Test
    void testReturnLoginStatusSuccessful() {
        String expectedMessage = "Welcome John, Doe it is great to see you again.";
        String actualMessage = login.returnLoginStatus(true);
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void testReturnLoginStatusFailed() {
        String expectedMessage = "Username or password incorrect, please try again.";
        String actualMessage = login.returnLoginStatus(false);
        assertEquals(expectedMessage, actualMessage);
    }
} {
    
}

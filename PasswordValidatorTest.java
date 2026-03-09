import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    @Test
    public void validPasswordTest() {
        assertTrue(PasswordValidator.isValid("Abc@1234"));
    }

    @Test
    public void passwordLessThan8Characters() {
        assertFalse(PasswordValidator.isValid("Ab@12"));
    }

    @Test
    public void passwordWithoutUppercase() {
        assertFalse(PasswordValidator.isValid("abc@1234"));
    }

    @Test
    public void passwordWithoutLowercase() {
        assertFalse(PasswordValidator.isValid("ABC@1234"));
    }

    @Test
    public void passwordWithoutNumber() {
        assertFalse(PasswordValidator.isValid("Abc@abcd"));
    }

    @Test
    public void passwordWithoutSpecialCharacter() {
        assertFalse(PasswordValidator.isValid("Abc12345"));
    }

    @Test
    public void passwordWithSpaces() {
        assertFalse(PasswordValidator.isValid("Abc@ 1234"));
    }
}
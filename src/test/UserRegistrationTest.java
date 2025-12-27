package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import registration.UserRegistration;
import registration.UserRegistrationException;

public class UserRegistrationTest {

    UserRegistration user = new UserRegistration();

    @Test
    void firstNameTest() throws UserRegistrationException {
        Assertions.assertTrue(user.validateFirstName("Aryan"));
        Assertions.assertTrue(user.validateFirstName("Ar"));
    }
    @Test
    void  lastNameTest() throws UserRegistrationException {
        Assertions.assertTrue(user.validateLastName("Aryan"));
    }

    @Test
    void mobileNumberTest() throws UserRegistrationException {
        Assertions.assertTrue(user.validateMobile("91 9919819801"));
    }

    @Test
    void passwordTest() throws UserRegistrationException {
        Assertions.assertTrue(user.validatePassword("Abc@1234"));
        Assertions.assertFalse(user.validatePassword("abc12345"));
    }


}

package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import registration.UserRegistration;

public class UserRegistrationTest {

    UserRegistration user = new UserRegistration();

    @Test
    void firstNameTest() {
        Assertions.assertTrue(user.validateFirstName("Aryan"));
        Assertions.assertTrue(user.validateFirstName("Ar"));
    }
    @Test
    void  lastNameTest(){
        Assertions.assertTrue(user.validateLastName("Aryan"));
    }

    @Test
    void mobileNumberTest() {
        Assertions.assertTrue(user.validateMobile("91 9919819801"));
    }

    @Test
    void passwordTest() {
        Assertions.assertTrue(user.validatePassword("Abc@1234"));
        Assertions.assertFalse(user.validatePassword("abc12345"));
    }


}

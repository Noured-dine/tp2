package ma.ac.uir;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class PersonTest {

    @Test
    void testGetAge() {
        Person person = new Person("Joey", "Doe", LocalDate.parse("2021-01-12"));
        long age = person.getAge();
        assertEquals(4, age);
    }
}

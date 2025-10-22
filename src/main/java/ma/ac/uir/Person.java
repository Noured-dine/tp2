package ma.ac.uir;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Person {
    private final LocalDate dateOfBirth;
    private final String givenName;
    private final String surname;

    Person(String givenName, String surname, LocalDate dateOfBirth) {
        this.givenName = givenName;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
    }
    String getDisplayName() {
        return surname + ", " + givenName;
    }

    long getAge() {
        return ChronoUnit.YEARS.between(dateOfBirth, LocalDate.now());
    }

}
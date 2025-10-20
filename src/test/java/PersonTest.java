import nl.jqno.equalsverifier.EqualsVerifier;
import org.example.Person;

public class PersonTest {
    public static void main(String[] args) {
        EqualsVerifier.forClass(Person.class).verify();
        System.out.println("Методи equals і hashCode реалізовано коректно!");
    }
}

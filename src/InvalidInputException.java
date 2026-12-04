// unchecked: thrown when a constructor or setter gets bad data (empty name, wrong phone, negative salary...)
public class InvalidInputException extends IllegalArgumentException {
    public InvalidInputException(String message) {
        super(message);
    }
}

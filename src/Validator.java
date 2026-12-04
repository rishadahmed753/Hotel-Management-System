// small helper so every class checks its data the same way
public final class Validator {
    private Validator() {
    }

    public static String notBlank(String field, String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public static int positive(String field, int value) {
        if (value <= 0) {
            throw new InvalidInputException(field + " must be greater than 0.");
        }
        return value;
    }

    public static int nonNegative(String field, int value) {
        if (value < 0) {
            throw new InvalidInputException(field + " cannot be negative.");
        }
        return value;
    }

    public static int range(String field, int value, int min, int max) {
        if (value < min || value > max) {
            throw new InvalidInputException(field + " must be between " + min + " and " + max + ".");
        }
        return value;
    }

    public static double positive(String field, double value) {
        if (value <= 0) {
            throw new InvalidInputException(field + " must be greater than 0.");
        }
        return value;
    }

    public static double nonNegative(String field, double value) {
        if (value < 0) {
            throw new InvalidInputException(field + " cannot be negative.");
        }
        return value;
    }

    // Bangladesh mobile number: 11 digits starting with 01
    public static String phone(String value) {
        String v = notBlank("Phone", value);
        if (!v.matches("01\\d{9}")) {
            throw new InvalidInputException("Phone must be 11 digits starting with 01 (example: 01711111111).");
        }
        return v;
    }
}

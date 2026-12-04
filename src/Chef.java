public class Chef extends Staff {
    private String specialty;

    public Chef(int userId, String name, String phone, int staffId, double salary, String specialty) {
        super(userId, name, phone, staffId, salary);
        this.specialty = Validator.notBlank("Specialty", specialty);
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = Validator.notBlank("Specialty", specialty);
    }

    public void cookFood() {
        System.out.println(getName() + " is cooking food. Specialty: " + specialty);
    }

    @Override
    public String getRole() {
        return "Chef";
    }
}

public class Receptionist extends Staff {
    private String shift;

    public Receptionist(int userId, String name, String phone, int staffId, double salary, String shift) {
        super(userId, name, phone, staffId, salary);
        this.shift = Validator.notBlank("Shift", shift);
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = Validator.notBlank("Shift", shift);
    }

    public void checkIn() {
        System.out.println(getName() + " is checking in a guest (" + shift + " shift).");
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }
}

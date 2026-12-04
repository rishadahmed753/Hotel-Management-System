public class Staff extends User {
    private int staffId;
    private double salary;

    public Staff(int userId, String name, String phone, int staffId, double salary) {
        super(userId, name, phone);
        this.staffId = Validator.positive("Staff ID", staffId);
        this.salary = Validator.nonNegative("Salary", salary);
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = Validator.positive("Staff ID", staffId);
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = Validator.nonNegative("Salary", salary);
    }

    public void viewSchedule() {
        System.out.println(getName() + " is checking the work schedule.");
    }

    @Override
    public String getRole() {
        return "Staff";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Staff ID: " + staffId);
        System.out.println("Salary: " + salary);
    }
}

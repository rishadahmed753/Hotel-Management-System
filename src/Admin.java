public class Admin extends User {
    private int adminId;

    public Admin(int userId, String name, String phone, int adminId) {
        super(userId, name, phone);
        this.adminId = Validator.positive("Admin ID", adminId);
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = Validator.positive("Admin ID", adminId);
    }

    public void generateReports() {
        System.out.println(getName() + " is generating hotel reports.");
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Admin ID: " + adminId);
    }
}

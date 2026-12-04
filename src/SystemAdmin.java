public class SystemAdmin extends Admin {
    private int accessLevel;

    public SystemAdmin(int userId, String name, String phone, int adminId, int accessLevel) {
        super(userId, name, phone, adminId);
        this.accessLevel = Validator.positive("Access level", accessLevel);
    }

    public int getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(int accessLevel) {
        this.accessLevel = Validator.positive("Access level", accessLevel);
    }

    public void resetPassword() {
        System.out.println(getName() + " reset a user password (access level " + accessLevel + ").");
    }

    @Override
    public String getRole() {
        return "System Admin";
    }
}

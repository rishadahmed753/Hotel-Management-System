public abstract class User {
    private int userId;
    private String name;
    private String phone;

    public User(int userId, String name, String phone) {
        this.userId = Validator.positive("User ID", userId);
        this.name = Validator.notBlank("Name", name);
        this.phone = Validator.phone(phone);
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = Validator.positive("User ID", userId);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Validator.notBlank("Name", name);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = Validator.phone(phone);
    }

    // simple login check, valid id means login ok
    public boolean login() {
        return userId > 0;
    }

    public void showInfo() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Role: " + getRole());
    }

    // every child class gives its own role
    public abstract String getRole();
}

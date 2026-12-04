public class CorporateGuest extends Guest {
    private String company;

    public CorporateGuest(int userId, String name, String phone, int guestId, String idNumber, String company) {
        super(userId, name, phone, guestId, idNumber);
        this.company = Validator.notBlank("Company", company);
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = Validator.notBlank("Company", company);
    }

    // fixed bulk rate discount in percent
    public double getBulkRate() {
        return 20.0;
    }

    @Override
    public String getRole() {
        return "Corporate Guest";
    }
}

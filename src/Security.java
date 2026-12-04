public class Security extends Staff {
    private int gateNo;

    public Security(int userId, String name, String phone, int staffId, double salary, int gateNo) {
        super(userId, name, phone, staffId, salary);
        this.gateNo = Validator.positive("Gate number", gateNo);
    }

    public int getGateNo() {
        return gateNo;
    }

    public void setGateNo(int gateNo) {
        this.gateNo = Validator.positive("Gate number", gateNo);
    }

    public void checkVisitor() {
        System.out.println(getName() + " is checking visitors at gate " + gateNo + ".");
    }

    @Override
    public String getRole() {
        return "Security";
    }
}

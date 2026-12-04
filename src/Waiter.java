public class Waiter extends Staff {
    private int tableNo;

    public Waiter(int userId, String name, String phone, int staffId, double salary, int tableNo) {
        super(userId, name, phone, staffId, salary);
        this.tableNo = Validator.positive("Table number", tableNo);
    }

    public int getTableNo() {
        return tableNo;
    }

    public void setTableNo(int tableNo) {
        this.tableNo = Validator.positive("Table number", tableNo);
    }

    public void takeOrder() {
        System.out.println(getName() + " is taking an order at table " + tableNo + ".");
    }

    @Override
    public String getRole() {
        return "Waiter";
    }
}

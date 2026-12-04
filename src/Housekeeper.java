public class Housekeeper extends Staff {
    private int floorNo;

    public Housekeeper(int userId, String name, String phone, int staffId, double salary, int floorNo) {
        super(userId, name, phone, staffId, salary);
        this.floorNo = Validator.positive("Floor number", floorNo);
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = Validator.positive("Floor number", floorNo);
    }

    public void cleanRoom() {
        System.out.println(getName() + " is cleaning rooms on floor " + floorNo + ".");
    }

    @Override
    public String getRole() {
        return "Housekeeper";
    }
}

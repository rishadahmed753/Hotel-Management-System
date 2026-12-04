public class Driver extends Staff {
    private String vehicleNo;

    public Driver(int userId, String name, String phone, int staffId, double salary, String vehicleNo) {
        super(userId, name, phone, staffId, salary);
        this.vehicleNo = Validator.notBlank("Vehicle number", vehicleNo);
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = Validator.notBlank("Vehicle number", vehicleNo);
    }

    public void pickGuest() {
        System.out.println(getName() + " is picking up a guest in vehicle " + vehicleNo + ".");
    }

    @Override
    public String getRole() {
        return "Driver";
    }
}

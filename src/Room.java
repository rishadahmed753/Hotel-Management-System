public class Room {
    private int roomNo;
    private String roomType;
    private double price;        // price per night
    private boolean available;

    public Room(int roomNo, String roomType, double price) {
        this.roomNo = Validator.positive("Room number", roomNo);
        this.roomType = Validator.notBlank("Room type", roomType);
        this.price = Validator.positive("Price", price);
        this.available = true;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = Validator.positive("Room number", roomNo);
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = Validator.notBlank("Room type", roomType);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = Validator.positive("Price", price);
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Room " + roomNo + " (" + roomType + ", Tk " + price + "/night, "
                + (available ? "available" : "booked") + ")";
    }
}

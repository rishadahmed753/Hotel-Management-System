public class VIPGuest extends Guest {
    private int vipLevel;

    public VIPGuest(int userId, String name, String phone, int guestId, String idNumber, int vipLevel) {
        super(userId, name, phone, guestId, idNumber);
        this.vipLevel = Validator.range("VIP level", vipLevel, 1, 5);
    }

    public int getVipLevel() {
        return vipLevel;
    }

    public void setVipLevel(int vipLevel) {
        this.vipLevel = Validator.range("VIP level", vipLevel, 1, 5);
    }

    // 5% discount for each vip level
    public double getDiscount() {
        return vipLevel * 5.0;
    }

    @Override
    public String getRole() {
        return "VIP Guest";
    }
}

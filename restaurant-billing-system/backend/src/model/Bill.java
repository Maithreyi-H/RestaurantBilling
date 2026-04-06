public class Bill {
    private int billId;
    private double totalAmount;
    private String date;

    public Bill() {
    }

    public Bill(int billId, double totalAmount, String date) {
        this.billId = billId;
        this.totalAmount = totalAmount;
        this.date = date;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
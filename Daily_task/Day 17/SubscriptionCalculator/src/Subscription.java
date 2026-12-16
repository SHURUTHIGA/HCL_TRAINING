import java.time.*;

public class Subscription {

    private int id;
    private String customerName;
    private LocalDate startDate;
    private int validityDays;

    public Subscription(int id, String customerName, LocalDate startDate, int validityDays) {
        this.id = id;
        this.customerName = customerName;
        this.startDate = startDate;
        this.validityDays = validityDays;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getValidityDays() {
        return validityDays;
    }

    public LocalDate getExpiryDate() {
        return startDate.plusDays(validityDays);
    }
}
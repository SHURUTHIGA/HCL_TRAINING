
import java.time.LocalDate;

public class Subscription {

    private int id;
    private String customerName;
    private LocalDate startDate;
    private int durationMonths;
    private int gracePeriodDays;

    public Subscription(int id, String customerName,
                        LocalDate startDate,
                        int durationMonths,
                        int gracePeriodDays) {

        this.id = id;
        this.customerName = customerName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.gracePeriodDays = gracePeriodDays;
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

    public int getDurationMonths() {
        return durationMonths;
    }

    public int getGracePeriodDays() {
        return gracePeriodDays;
    }
}

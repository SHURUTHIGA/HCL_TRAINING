import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class SubscriptionService {

    private List<Subscription> subscriptions = new ArrayList<>();

    public void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    // Returns Optional instead of null
    public Optional<Subscription> findById(int id) {

        return subscriptions.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    public void displaySubscriptionDetails(int id) {

        Subscription sub = findById(id)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException("Subscription ID " + id + " not found."));

        LocalDate today = LocalDate.now();
        LocalDate expiry = sub.getExpiryDate();

        long daysRemaining = ChronoUnit.DAYS.between(today, expiry);

        System.out.println("Customer : " + sub.getCustomerName());
        System.out.println("Start Date : " + sub.getStartDate());
        System.out.println("Expiry Date : " + expiry);

        if (daysRemaining >= 0) {
            System.out.println("Days Remaining : " + daysRemaining);
        } else {
            System.out.println("Expired " + Math.abs(daysRemaining) + " days ago");
        }

        LocalDate grace = expiry.plusDays(7);
        System.out.println("Grace Period Ends : " + grace);

        ZonedDateTime ist = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utc = ist.withZoneSameInstant(ZoneId.of("UTC"));

        System.out.println("\nCurrent IST : " + ist);
        System.out.println("Current UTC : " + utc);
    }
}
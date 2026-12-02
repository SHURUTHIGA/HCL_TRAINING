
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        SubscriptionCalculator calculator = new SubscriptionCalculator();

        // Create subscriptions
        Subscription s1 = new Subscription(
                101,
                "Arun",
                LocalDate.of(2026, 12, 1),
                3,
                7
        );

        Subscription s2 = new Subscription(
                102,
                "Priya",
                LocalDate.of(2026, 10, 1),
                2,
                5
        );

        // Add subscriptions
        service.addSubscription(s1);
        service.addSubscription(s2);

        // Find subscription using Optional
        System.out.println("===== SUBSCRIPTION DETAILS =====");

        service.findById(101).ifPresent(subscription -> {

            System.out.println("Customer: " + subscription.getCustomerName());

            System.out.println("Start Date: " + subscription.getStartDate());

            System.out.println("Expiry Date: "
                    + calculator.calculateExpiryDate(subscription));

            System.out.println("Days Remaining: "
                    + calculator.calculateDaysRemaining(subscription));

            System.out.println("Grace Period Expiry: "
                    + calculator.calculateGracePeriodExpiry(subscription));

            System.out.println("Active: "
                    + calculator.isSubscriptionActive(subscription));

            System.out.println("In Grace Period: "
                    + calculator.isInGracePeriod(subscription));
        });

        // Custom exception demonstration
        System.out.println("\n===== SEARCH TEST =====");

        try {
            Subscription subscription = service.getSubscriptionById(999);
            System.out.println(subscription.getCustomerName());

        } catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // IST to UTC conversion
        System.out.println("\n===== TIME ZONE CONVERSION =====");

        ZonedDateTime indiaTime = ZonedDateTime.now(
                ZoneId.of("Asia/Kolkata")
        );

        ZonedDateTime utcTime = indiaTime.withZoneSameInstant(
                ZoneId.of("UTC")
        );

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss z");

        System.out.println("India Time: " + indiaTime.format(formatter));
        System.out.println("UTC Time: " + utcTime.format(formatter));
  

}
}

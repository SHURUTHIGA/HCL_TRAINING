
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SubscriptionCalculator {

    // Calculate subscription expiry date
    public LocalDate calculateExpiryDate(Subscription subscription) {

        return subscription.getStartDate()
                .plusMonths(subscription.getDurationMonths());
    }

    // Calculate remaining days
    public long calculateDaysRemaining(Subscription subscription) {

        LocalDate expiryDate = calculateExpiryDate(subscription);

        return ChronoUnit.DAYS.between(
                LocalDate.now(),
                expiryDate
        );
    }

    // Calculate grace period expiry date
    public LocalDate calculateGracePeriodExpiry(Subscription subscription) {

        return calculateExpiryDate(subscription)
                .plusDays(subscription.getGracePeriodDays());
    }

    // Check whether subscription is active
    public boolean isSubscriptionActive(Subscription subscription) {

        return !LocalDate.now().isAfter(calculateExpiryDate(subscription));
    }

    // Check whether subscription is within grace period
    public boolean isInGracePeriod(Subscription subscription) {

        LocalDate today = LocalDate.now();

        LocalDate expiryDate = calculateExpiryDate(subscription);

        LocalDate graceExpiry = calculateGracePeriodExpiry(subscription);

        return today.isAfter(expiryDate)
                && !today.isAfter(graceExpiry);
    }
}

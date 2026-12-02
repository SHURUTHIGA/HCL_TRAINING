
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SubscriptionService {

    private Map<Integer, Subscription> subscriptions;

    public SubscriptionService() {
        subscriptions = new HashMap<>();
    }

    public void addSubscription(Subscription subscription) {
        subscriptions.put(subscription.getId(), subscription);
    }

    public Optional<Subscription> findById(int id) {
        return Optional.ofNullable(subscriptions.get(id));
    }

    public Subscription getSubscriptionById(int id) {
        return findById(id)
                .orElseThrow(() ->
                    new SubscriptionNotFoundException(
                        "Subscription not found with ID: " + id
                    )
                );
    }
}

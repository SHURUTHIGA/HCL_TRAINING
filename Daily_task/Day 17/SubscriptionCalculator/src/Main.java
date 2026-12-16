import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SubscriptionService service = new SubscriptionService();

        service.addSubscription(
                new Subscription(101, "Rahul",
                        LocalDate.of(2026, 11, 15), 30));

        service.addSubscription(
                new Subscription(102, "Anitha",
                        LocalDate.of(2026, 10, 20), 45));

        service.addSubscription(
                new Subscription(103, "Karthik",
                        LocalDate.of(2026, 9, 25), 60));

        System.out.print("Enter Subscription ID: ");
        int id = sc.nextInt();

        try {
            service.displaySubscriptionDetails(id);
        }
        catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
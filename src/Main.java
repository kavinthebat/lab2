import billing.CampingStore;
import model.CorporateTent;
import model.SleepingBag;
import model.Tent;
import model.UserTent;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {
  public static void main(String[] args) {
    SleepingBag bag = new SleepingBag("Походный", 400);
    CampingStore smsStore = new CampingStore(new SmsNotification());
    Tent user = new UserTent("Тропа", 1000);
    smsStore.processPayment(user, "+79991234567", user.calculateFinalPrice(bag, true).doubleValue());

    CampingStore emailStore = new CampingStore(new EmailNotification());
    Tent corporate = new CorporateTent("Турклуб", 1000, "4-местная", 5);
    emailStore.processPayment(corporate, "club@example.com",
        corporate.calculateFinalPrice("CAMP10").doubleValue());
    CampingStore.printGlobalStats();
  }
}

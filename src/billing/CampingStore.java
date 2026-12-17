package billing;

import model.Tent;
import service.NotificationService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class CampingStore {
  private static int totalOrdersCount;
  private static double totalRevenue;
  private final NotificationService notificationService;

  public CampingStore(NotificationService notificationService) {
    this.notificationService = Objects.requireNonNull(notificationService);
  }
  public static int getTotalOrdersCount() { return totalOrdersCount; }
  public static double getTotalRevenue() { return totalRevenue; }

  public void processPayment(Tent tent, String contact, double finalPrice) {
    if (tent == null || !Double.isFinite(finalPrice) || finalPrice <= 0) {
      System.out.println("[WARN] Некорректная оплата; статистика не изменена.");
      return;
    }
    BigDecimal amount = BigDecimal.valueOf(finalPrice).setScale(2, RoundingMode.HALF_UP);
    if (amount.signum() <= 0) {
      System.out.println("[WARN] Сумма после округления равна нулю; оплата отклонена.");
      return;
    }
    totalRevenue = BigDecimal.valueOf(totalRevenue).add(amount).doubleValue();
    totalOrdersCount++;
    notificationService.sendNotification(
        tent.getName() + ": оплачено " + amount.toPlainString() + " руб.", contact);
  }
  public static void printGlobalStats() {
    System.out.printf("Оплачено заказов: %d%nВыручка: %.2f руб.%n",
        totalOrdersCount, totalRevenue);
  }
}

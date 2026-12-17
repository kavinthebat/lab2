package model;

import java.math.BigDecimal;

public class CorporateTent extends Tent {
  private final int activeLicensesCount;

  public CorporateTent(String name, double basePrice, String tariff, int activeLicensesCount) {
    super(name, basePrice, tariff);
    if (activeLicensesCount < 1) {
      System.out.println("[WARN] Количество комплектов меньше 1; установлено 1.");
      activeLicensesCount = 1;
    }
    this.activeLicensesCount = activeLicensesCount;
  }
  public int getActiveLicensesCount() { return activeLicensesCount; }

  @Override
  public BigDecimal calculateBillingPrice() {
    return calculateTariffPrice().multiply(BigDecimal.valueOf(activeLicensesCount));
  }
  @Override
  public BigDecimal calculateFinalPrice(String promoCode) {
    System.out.println("[WARN] Корпоративным клиентам промокоды не применяются.");
    return calculateBillingPrice();
  }
}

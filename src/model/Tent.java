package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public abstract class Tent {
  private final String name;
  private final BigDecimal basePrice;
  private final String tariff;
  private SleepingBag appliedOption = null;

  protected Tent(String name, double basePrice) {
    this(name, basePrice, "2-местная");
  }

  protected Tent(String name, double basePrice, String tariff) {
    this.name = Objects.requireNonNull(name);
    if (!Double.isFinite(basePrice) || basePrice <= 0
        || BigDecimal.valueOf(basePrice).setScale(2, RoundingMode.HALF_UP).signum() == 0) {
      System.out.println("[WARN] Некорректная базовая цена; установлено 100.00 руб.");
      basePrice = 100.0;
    }
    this.basePrice = BigDecimal.valueOf(basePrice).setScale(2, RoundingMode.HALF_UP);
    if (tariff == null) {
      System.out.println("[WARN] Тариф не задан; используется 2-местная.");
      tariff = "2-местная";
    }
    this.tariff = tariff;
  }

  protected final BigDecimal tariffFactor() {
    return switch (tariff) {
      case "2-местная" -> BigDecimal.ONE;
      case "4-местная" -> new BigDecimal("1.60"); // База + 60%.
      case "Кемпинговый шатер" -> new BigDecimal("2.30"); // База + 130%.
      default -> {
        System.out.println("[WARN] Неизвестный тариф: " + tariff + "; коэффициент 1.00.");
        yield BigDecimal.ONE;
      }
    };
  }

  public abstract BigDecimal calculateBillingPrice();

  protected final BigDecimal calculateTariffPrice() {
    return basePrice.multiply(tariffFactor()).setScale(2, RoundingMode.HALF_UP);
  }

  public BigDecimal calculateFinalPrice() { return calculateBillingPrice(); }

  public BigDecimal calculateFinalPrice(String promoCode) {
    if ("CAMP10".equals(promoCode)) {
      return calculateBillingPrice().multiply(new BigDecimal("0.90"))
          .setScale(2, RoundingMode.HALF_UP);
    }
    System.out.println("[WARN] Промокод не распознан; скидка не применяется.");
    return calculateBillingPrice();
  }

  public BigDecimal calculateFinalPrice(SleepingBag bag) { return addBag(bag); }
  public BigDecimal calculateFinalPrice(SleepingBag bag, boolean warm) {
    return addBag(bag, warm);
  }
  public BigDecimal addBag(SleepingBag bag) { return addBag(bag, false); }

  public BigDecimal addBag(SleepingBag bag, boolean warm) {
    appliedOption = Objects.requireNonNull(bag, "Выберите спальник");
    BigDecimal bagFactor = warm ? new BigDecimal("1.5") : BigDecimal.ONE;
    BigDecimal bagCost = bag.getPrice().multiply(bagFactor);
    return calculateFinalPrice().add(bagCost).setScale(2, RoundingMode.HALF_UP);
  }

  public String getName() { return name; }
  public BigDecimal getBasePrice() { return basePrice; }
  public String getTariff() { return tariff; }
  public SleepingBag getAppliedOption() { return appliedOption; }
}

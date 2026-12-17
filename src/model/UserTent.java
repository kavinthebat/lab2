package model;

import java.math.BigDecimal;

public class UserTent extends Tent {
  public UserTent(String name, double basePrice) { super(name, basePrice); }
  public UserTent(String name, double basePrice, String tariff) {
    super(name, basePrice, tariff);
  }
  @Override
  public BigDecimal calculateBillingPrice() { return calculateTariffPrice(); }
}

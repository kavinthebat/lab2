package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class SleepingBag {
  private final String name;
  private BigDecimal price;

  public SleepingBag(String name, double price) {
    this.name = Objects.requireNonNull(name);
    setPrice(price);
  }

  public String getName() { return name; }
  public BigDecimal getPrice() { return price; }

  public void setPrice(double price) {
    if (!Double.isFinite(price) || price < 0) {
      throw new IllegalArgumentException("Цена спальника должна быть конечной и неотрицательной");
    }
    this.price = BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP);
  }
}

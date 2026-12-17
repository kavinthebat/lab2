package service.impl;

import service.NotificationService;

public class SmsNotification implements NotificationService {
  @Override
  public void sendNotification(String message, String recipient) {
    boolean valid = recipient != null
        && ((recipient.startsWith("+7") && recipient.length() == 12)
        || (recipient.startsWith("8") && recipient.length() == 11));
    if (valid) {
      String digits = recipient.startsWith("+") ? recipient.substring(1) : recipient;
      valid = digits.chars().allMatch(c -> c >= '0' && c <= '9');
    }
    if (valid) {
      System.out.printf("[SMS] На номер %s отправлено сообщение: %s%n", recipient, message);
    } else {
      System.out.println("[WARN] Некорректный номер SMS; уведомление не отправлено.");
    }
  }
}

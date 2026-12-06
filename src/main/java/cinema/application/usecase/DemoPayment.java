package cinema.application.usecase;

public class DemoPayment implements PaymentStrategy {
    public void validate(double total) {
        if (total <= 0) throw new IllegalArgumentException("Корзина пуста");
    }
}
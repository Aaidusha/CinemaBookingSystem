package cinema.application.usecase;

public interface PaymentStrategy {
    void validate(double total);
}
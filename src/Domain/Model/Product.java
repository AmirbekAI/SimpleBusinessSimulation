package Domain.Model;

import java.util.UUID;

public class Product {
    private final UUID productId;
    private final String name;
    private double price;
    private double manufacturePrice;
    private double decayRate;

    public Product(String name, double price, double manufacturePrice, double decayRate) {
        this.productId = UUID.randomUUID();
        this.name = name;
        this.price = price;
        this.manufacturePrice = manufacturePrice;
        this.decayRate = decayRate;
    }

    public Product(UUID id, String name, double price, double manufacturePrice, double decayRate) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.manufacturePrice = manufacturePrice;
        this.decayRate = decayRate;
    }

    public UUID getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getManufacturePrice() {
        return manufacturePrice;
    }

    public double getDecayRate() {
        return decayRate;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setManufacturePrice(double manufacturePrice) {
        this.manufacturePrice = manufacturePrice;
    }

    public void setDecayRate(double decayRate) {
        this.decayRate = decayRate;
    }

    public void decayValue(double decayCoefficient) {
        this.price = this.price - (decayCoefficient * this.decayRate);
    }
}

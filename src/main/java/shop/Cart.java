package shop;

import java.util.*;

public class Cart {
    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode;

    public void addItem(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int newQty = items.getOrDefault(name, 0) + quantity;
        if (newQty > 10) {
            throw new IllegalArgumentException("Maximum 10 of any one item in the cart");
        }
        items.put(name, newQty);
    }

    public void removeItem(String name) {
        items.remove(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public double getSubtotal() {
        double sum = 0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            sum += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return sum;
    }

    public void applyDiscountCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.discountCode = code;
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(discountCode)) {
            return subtotal * 0.90;
        }
        if ("SAVE20".equals(discountCode) && subtotal >= 100) {
            return subtotal * 0.80;
        }
        return subtotal;
    }

    public double getShippingCost() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= 50 ? 0.0 : 5.0;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShippingCost();
    }


    public double calculateDiscountedSubtotal(double subtotal, String code) {
        if (code.equals("NONE")) {
            return subtotal;
        }
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        if (code.equals("SAVE10")) {
            return subtotal * 0.90;
        }
        // SAVE20
        if (subtotal >= 100) {
            return subtotal * 0.80;
        }
        return subtotal;
    }

    public double calculateShippingCost(double discountedSubtotal) {
        return discountedSubtotal >= 50 ? 0.0 : 5.0;
    }
}
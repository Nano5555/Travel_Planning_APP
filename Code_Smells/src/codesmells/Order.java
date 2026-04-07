package codesmells;

import java.util.List;

public class Order {
    private List<Item> items;
    private String customerName;
    private String customerEmail;

    private static final double GIFTCARDDISCOUNT = 10.0;
    private static final double GETLARGEORDERDISCOUNTTHRESHOLD = 100.0;
    private static final double LARGEORDERDISCOUNTRATE = 0.9;

    public Order(List<Item> items, String customerName, String customerEmail) {
        this.items = items;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public double calculateTotalPrice() {
        double total = 0.0;

        for (Item item : items) {
            total += calculateItemTotal(item);
        }

        total = applyGiftCardDiscount(total);
        total = applyLargeOrderDiscount(total);

        return total;
    }

    private double calculateItemTotal(Item item) {
        double total = 0.0;
        double price = item.calculateDiscountedPrice();
        total += price;
        if (item instanceof TaxableItem) {
            TaxableItem taxableItem = (TaxableItem) item;
            double tax = taxableItem.getTaxRate() / 100.0 * item.getPrice();
            total += tax;
        }
        return total;
    }

    private double applyGiftCardDiscount(double total) {
        if (hasGiftCard()) {
            total -= GIFTCARDDISCOUNT;
        }
        return total;
    }

    private double applyLargeOrderDiscount(double total) {
        if (total > GETLARGEORDERDISCOUNTTHRESHOLD) {
            total *= LARGEORDERDISCOUNTRATE;
        }

        return total;
    }


    public void sendConfirmationEmail() {
        String message = "Thank you for your order, " + customerName + "!\n\n" +
                "Your order details:\n";
        for (Item item : items) {
            message += item.getName() + " - " + item.getPrice() + "\n";
        }
        message += "Total: " + calculateTotalPrice();
        EmailSender.sendEmail(customerEmail, "Order Confirmation", message);
    }


    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public boolean hasGiftCard() {
        for (Item item : items) {
            if (item.isGiftCard()) {
                return  true;
            }
        }
        return false;
    }

    public void printOrder() {
        System.out.println("Order Details:");
        for (Item item : items) {
            System.out.println(item.getName() + " - " + item.getPrice());
        }
    }

    public void addItemsFromAnotherOrder(Order otherOrder) {
        for (Item item : otherOrder.getItems()) {
            items.add(item);
        }
    }

}


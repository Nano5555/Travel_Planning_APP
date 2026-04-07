package codesmells;

class Item {
    private String name;
    private double price;
    private int quantity;
    private boolean isGiftCard;
    private double discountAmount;
    private DiscountStrategy discountStrategy;

    public Item(String name, double price, int quantity, DiscountType discountType, double discountAmount, boolean isGiftCard) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discountAmount = discountAmount;
        this.isGiftCard = isGiftCard;
        
        if(discountType == DiscountType.AMOUNT) {
            this.discountStrategy = new AmountDiscount();
        } else if (discountType == DiscountType.PERCENTAGE) {
            this.discountStrategy = new PercentageDiscount();
        } else {
        this.discountStrategy = null;
        }
        
    }

    public boolean isGiftCard() {
        return isGiftCard;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double calculateDiscountedPrice() {
        if(discountStrategy != null){
            double discountedPrice = discountStrategy.applyDiscount(price, discountAmount);
            return discountedPrice * quantity;
        } 
        return price * quantity;
    }

}

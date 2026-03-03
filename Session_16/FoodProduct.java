package Session_16;

public class FoodProduct extends Product{
    private int discountPercent;

    public FoodProduct(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    double calculateFinalPrice() {
        return (this.getPrice() - (this.getPrice() * discountPercent / 100));
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(int discountPercent) {

        this.discountPercent = discountPercent;
    }

    public void displayInfor(){

        System.out.printf("\nMã sản phẩm: %s - Tên sản phẩm: %s - Giá: %.2f - Phần trăm giảm giá: %d", this.getId(), this.getName(), this.getPrice(), this.getDiscountPercent());
    }
}

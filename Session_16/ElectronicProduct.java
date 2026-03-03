package Session_16;

public class ElectronicProduct extends Product{
    private int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;

    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    double calculateFinalPrice() {

        if(this.getWarrantyMonths() > 12){
            return this.getPrice() + 1000000;
        }else {
            return this.getPrice();
        }
    }

    public void displayInfor(){
        System.out.printf("Mã sản phẩm: %s - Tên sản phẩm: %s - Giá: %.2f - Số tháng bảo hành: %d", this.getId(), this.getName(), this.getPrice(), this.getWarrantyMonths());
    }
}

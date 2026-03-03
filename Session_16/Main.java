package Session_16;

import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ProductRepository productRepository = new ProductRepository();

        ElectronicProduct e1 = new ElectronicProduct("E001", "Máy giặt", 1000000, 12);
        ElectronicProduct e2 = new ElectronicProduct("E002", "Tủ lạnh", 4000000, 24);

        FoodProduct f1 = new FoodProduct("F001", "Gà rán", 30000, 10);
        FoodProduct f2 = new FoodProduct("F002", "Cơm rang", 40000, 5);

        productRepository.arrayList.add(e1);
        productRepository.arrayList.add(e2);

        productRepository.arrayList.add(f1);
        productRepository.arrayList.add(f2);

        for(Product product: productRepository.arrayList){

            if(product instanceof ElectronicProduct){

                ((ElectronicProduct) product).displayInfor();
                System.out.printf("Thành tiền : %.2f", product.calculateFinalPrice());
            }

            if(product instanceof FoodProduct){
                ((FoodProduct) product).displayInfor();

                System.out.printf("Thành tiền : %.2f", product.calculateFinalPrice());
            }
        }

        System.out.print("\nMời nhập id sản phẩm cần tìm : ");
        String id = sc.nextLine();

        for(Map.Entry<String, Product> entry: productRepository.hashMap.entrySet()){
            if(entry.getKey().equals(id)){

                if(entry.getValue() instanceof ElectronicProduct)
                    ((ElectronicProduct) entry.getValue()).displayInfor();
            }

            if(entry.getKey().equals(id)){
                if(entry.getValue() instanceof FoodProduct)
                    ((FoodProduct) entry.getValue()).displayInfor();
            }
        }
    }
}

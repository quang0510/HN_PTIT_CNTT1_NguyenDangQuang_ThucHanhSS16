package Session_16;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository implements IRespository{
    ArrayList<Product> arrayList = new ArrayList<>();

    HashMap<String, Product> hashMap = new HashMap<>();

    @Override
    public boolean add(Object item) {
        if(item != null){
            arrayList.add((Product) item);
            hashMap.put( ((Product) item).getId(), (Product) item);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeById(String id) {

        for (Product product: arrayList){
            if(product.getId().equalsIgnoreCase(id)){
                arrayList.remove(product);
                return true;
            }
        }
        return false;
    }

    @Override
    public Object findById(String id) {

        for(Map.Entry<String, Product> entry: hashMap.entrySet()){

            if(entry.getKey().equals(id)){
                return  entry.getValue();
            }
        }
        return null;
    }

    @Override
    public List<Product> findAll() {
        return List.of();
    }
}

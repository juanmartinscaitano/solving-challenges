package Model;

import java.util.ArrayList;
import java.util.List;

public class Product {
    public int id;
    public String name;
    public Double price;

    //this is just to remember how to create and call a list
    public static void product1(){
        List<Product> productList = new ArrayList<>();

        Product product1 = new Product();
        product1.id = 1;
        product1.name = "Beans";

        //US price of Dry Pinto Beans, 454g
        product1.price = 1.44;

        productList.add(product1);

        System.out.println(productList.get(0).name + " | price: " + product1.price);

    }
}

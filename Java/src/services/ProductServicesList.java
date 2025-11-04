package services;

import Model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductServicesList {

    public static void ProductsStorage() {
        List<Product> productList = new ArrayList<>();

        Product product2 = new Product();

        product2.name = "Brown rice";

        //US price, 907g
        product2.price = 1.37;
    }
}


//use id of twelve numbers (wallmart universal product code)
//none of the can be the same
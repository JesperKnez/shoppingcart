package managers;

import managers.products.Product;
import managers.products.ProductManager;

import java.util.Optional;

public class DiscountManager
{
    private final ProductManager productManager;

    public DiscountManager(ProductManager productManager)
    {
        this.productManager = productManager;
    }

    public void setDiscountPercentage(boolean bulk)
    {
        IO.println("What product would you like to put on sale?");

        Optional<Product> result = this.productManager.getProductToModify();

        if (result.isEmpty()) {
            IO.println("Product not found!");
            return;
        }

        Product productToModify = result.orElse(null);

        if (bulk) {
            int bulkDiscountPercentage = Integer.parseInt(IO.readln("What is the bulk discount percentage?\n"));
            productToModify.setBulkDiscountPercentage(bulkDiscountPercentage);
        } else {

            int discountPercentage = Integer.parseInt(IO.readln("What is the discount percentage?\n"));

            productToModify.setDiscountPercentage(discountPercentage);
        }

    }

    public void setDiscountedPrice()
    {
        IO.println("What product would you like to put on sale?");

        Optional<Product> result = this.productManager.getProductToModify();

        if (result.isEmpty()) {
            IO.println("Product not found!");
            return;
        }

        Product productToModify = result.orElse(null);

        int discountedPrice = Integer.parseInt(IO.readln("What is the discounted price?"));

        productToModify.setDiscountedPrice(discountedPrice);
    }

    public void setBulkThreshold()
    {
        IO.println("What product would you like to offer bulk discount for?");

        Optional<Product> result = this.productManager.getProductToModify();

        if (result.isEmpty()) {
            IO.println("Product not found!");
            return;
        }

        Product productToModify = result.orElse(null);

        int bulkThreshold = Integer.parseInt(IO.readln("What is the bulk threshold?"));

        productToModify.setBulkThreshold(bulkThreshold);
    }


}

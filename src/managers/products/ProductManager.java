package managers.products;

import managers.StockManager;

import java.util.ArrayList;
import java.util.Optional;

public class ProductManager
{
    private final StockManager stockManager;
    private final ArrayList<Product> products;

    public StockManager getStockManager()
    {
        return stockManager;
    }

    public Product[] getProducts()
    {
        return products.toArray(new Product[0]);
    }

    public void createProduct()
    {
        int id = this.products.size() + 1;
        String name = IO.readln("What is the name of the product?");
        float price = Float.parseFloat(IO.readln("What is the price of the product?"));

        Product newProduct = new Product(id, name, price);

        this.products.add(newProduct);
    }

    public void deleteProduct()
    {
        // Print a list of the product names and let the user choose
        // Get the corresponding ID of the product
        // Delete the product
        IO.println("What product would you like to delete?");

        for (Product product : products) {
            int id = product.getId();
            String name = product.getName();

            IO.println(id + " - " + name);
        }

        int idToDelete = Integer.parseInt(IO.readln("Type the ID of the product to delete:"));

        boolean success = products.removeIf(product -> product.getId() == idToDelete);

        if (success) {
            this.stockManager.removeItemFromStock(idToDelete); // Very important to remove product from stock to keep state synchronized!
        }

    }

    public ProductManager(StockManager stockManager)
    {
        this.products = new ArrayList<Product>();
        this.stockManager = stockManager;
    }

    public Optional<Product> getProductToModify()
    {
        for (Product product : products) {
            int id = product.getId();
            String name = product.getName();

            IO.println(id + " - " + name);
        }

        int productIdToModify = Integer.parseInt(IO.readln("Type the ID of the product to modify:"));

        return products.stream().filter(product -> product.getId() == productIdToModify).findFirst();
    }

    public Optional<Product> getProductById(int id)
    {
        return products.stream().filter(product -> product.getId() == id).findFirst();
    }

}

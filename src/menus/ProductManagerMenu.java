package menus;

import managers.NavigationManager;
import managers.products.Product;
import managers.products.ProductManager;

public class ProductManagerMenu extends BaseMenu
{
    private final ProductManager productManager;
    private final boolean isInMenu = true;

    public ProductManagerMenu(String title, ProductManager productManager)
    {
        super(title);
        this.productManager = productManager;
    }

    @Override
    public void show()
    {
        this.printMenuTitle();

        IO.println("Welcome to the product manager! Choose an option:");
        IO.println("1. View all products.");
        IO.println("2. Create a new product.");
        IO.println("3. Delete a product.");
        IO.println("4. Exit.");

        final int choice = Integer.parseInt(IO.readln("Enter your choice:\n"));

        switch (choice) {
            case 1:
                this.printAllProductsToScreen();
                break;
            case 2:
                this.productManager.createProduct();
                break;
            case 3:
                this.productManager.deleteProduct();
                break;
            case 4:
                this.navigationManager.goBack();
                break;
        }
    }

    private void printAllProductsToScreen()
    {
        Product[] products = this.productManager.getProducts();
        if (products.length == 0) {
            IO.println("No products found!");
            return;
        }
        for (Product product : products) {
            IO.println(product.getName());
        }
    }
}

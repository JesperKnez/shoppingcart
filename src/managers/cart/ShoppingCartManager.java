package managers.cart;

import managers.products.Product;
import managers.products.ProductManager;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Optional;

public class ShoppingCartManager
{
    private final ProductManager productManager;

    private final LinkedList<CartItem> items = new LinkedList<>();
    private float totalPrice;

    public ShoppingCartManager(ProductManager productManager)
    {
        this.productManager = productManager;
    }

    public LinkedList<CartItem> getItems()
    {
        return items;
    }

    public void addItem()
    {
        Product[] availableProducts = this.productManager.getProducts();

        var availableProductsFiltered = Arrays.stream(availableProducts).filter(product -> this.productManager.getStockManager().getStock(product.getId()) > 0); // Filter products with available stock

        IO.println("AVAILABLE PRODUCTS: ");
        availableProductsFiltered.forEach(product -> {
            IO.println(product.getId() + " - " + product.getName() + " -  €" + product.getPrice());
        });
        int productId = Integer.parseInt(IO.readln("Type the ID of the product you would like to add:\n"));
        addItem(productId);
    }

    public void addItem(int productId)
    {
        // If the product is already in the cart, increase the quantity instead of adding a new item
        if (getItems().stream().anyMatch(item -> item.getProduct().getId() == productId)) {
            CartItem cartItem = getItems().stream().filter(item -> item.getProduct().getId() == productId).findFirst().orElse(null);
            if (cartItem != null) {
                cartItem.setQuantity(cartItem.getQuantity() + 1);
                productManager.getStockManager().removeStock(productId, 1);
            }
            return;
        }

        Optional<Product> result = productManager.getProductById(productId);
        if (result.isEmpty()) {
            return;
        }

        Product product = result.orElse(null);

        productManager.getStockManager().removeStock(productId, 1);
        CartItem cartItem = new CartItem(product);
        items.add(cartItem);
    }

    public void removeItem()
    {
        LinkedList<CartItem> cartItems = this.getItems();

        IO.println("CART ITEMS:");
        for (CartItem cartItem : cartItems) {
            IO.println(cartItem.getProduct().getId() + " - " + cartItem.getProduct().getName() + " - " + cartItem.getQuantity() + " = €" + cartItem.getTotalPrice());
        }
        int productId = Integer.parseInt(IO.readln("Type the ID of the product you would like to remove:\n"));
        removeItem(productId);
    }

    public void removeItem(int productId)
    {
        items.removeIf(item -> item.getProduct().getId() == productId);
    }

    public void calculateTotalFullPrice()
    {
        for (CartItem item : items) {
            totalPrice += item.getTotalPrice();
        }
    }

    public float getTotalPrice()
    {
        return totalPrice;
    }

}

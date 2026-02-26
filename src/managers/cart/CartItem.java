package managers.cart;

import managers.products.Product;

public class CartItem
{
    private final Product product;
    private int quantity = 1;

    public CartItem(Product product)
    {
        this.product = product;
    }


    public Product getProduct()
    {
        return product;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }

    //TODO: Add methods for increasing and decreasing quantity, should manage the stock too

    public float getTotalPrice()
    {
        return this.product.getPrice() * this.quantity;
    }

    public float getTotalDiscountedPrice()
    {
        return this.product.getDiscountedPrice() * this.quantity;
    }
}

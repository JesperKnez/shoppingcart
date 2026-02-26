package menus;

import managers.cart.CartItem;
import managers.cart.ShoppingCartManager;

import java.util.LinkedList;

public class ShoppingCartMenu extends BaseMenu
{
    private final ShoppingCartManager shoppingCartManager;

    public ShoppingCartMenu(String title, ShoppingCartManager shoppingCartManager)
    {
        super(title);

        this.shoppingCartManager = shoppingCartManager;
    }

    @Override
    public void show()
    {
        printMenuTitle();

        IO.println("Welcome to your shopping cart!");
        IO.println("What would you like to do?");
        IO.println("1. View cart.");
        IO.println("2. Add to cart.");
        IO.println("3. Remove from cart.");
        IO.println("4. Update quantities.");
        IO.println("5. Checkout.");
        IO.println("6. Exit.");

        int choice = Integer.parseInt(IO.readln("Enter your choice:\n"));
    }

    public void printCart()
    {
        LinkedList<CartItem> cartItems = this.shoppingCartManager.getItems();

        for (CartItem cartItem : cartItems) {
            IO.println(cartItem.getProduct().getId() + " - " + cartItem.getProduct().getName() + " - " + cartItem.getQuantity() + " = €" + cartItem.getTotalPrice());
        }
    }

    private void performChoice(int choice)
    {
        switch (choice) {
            case 1:
                printCart();
                break;
            case 2:
                this.shoppingCartManager.addItem();
                break;
        }
    }
}

package menus;

import managers.NavigationManager;

public class MainMenu extends BaseMenu
{
    public MainMenu(String title)
    {
        super(title);
    }

    @Override
    public void show()
    {
        this.printMenuTitle();

        IO.println("Welcome! Choose a menu to visit below:");
        IO.println("1. Products");
        IO.println("2. Discounts");
        IO.println("3. Stocks");

        final int choice = Integer.parseInt(IO.readln("Enter your choice:\n"));

        if (choice == 1) {
            this.navigationManager.goTo(MenuType.PRODUCTMANAGER);
        }
    }
}

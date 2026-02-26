import managers.DiscountManager;
import managers.NavigationManager;
import managers.products.ProductManager;
import managers.StockManager;
import menus.BaseMenu;
import menus.MainMenu;
import menus.MenuType;
import menus.ProductManagerMenu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main()
{
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println("Hello and welcome!");

    StockManager mainStockManager = new StockManager();

    ProductManager mainProductManager = new ProductManager(mainStockManager);


    MainMenu mainMenu = new MainMenu("Main Menu");
    ProductManagerMenu productManagerMenu = new ProductManagerMenu("Product Manager", mainProductManager);

    Map<MenuType, BaseMenu> menuMap = new HashMap<>();
    menuMap.put(MenuType.MAINMENU, mainMenu);
    menuMap.put(MenuType.PRODUCTMANAGER, productManagerMenu);
    NavigationManager navigationManager = new NavigationManager(menuMap);

    mainMenu.setNavigationManager(navigationManager);
    productManagerMenu.setNavigationManager(navigationManager);

    navigationManager.start();
//    mainProductManager.createProduct();
//    mainProductManager.createProduct();
//
//    mainProductManager.deleteProduct();
//
//    DiscountManager mainDiscountManager = new DiscountManager(mainProductManager);
//
//    mainDiscountManager.setDiscountPercentage(false);

//    for (int i = 1; i <= 5; i++) {
//        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//        IO.println("i = " + i);
//    }
}

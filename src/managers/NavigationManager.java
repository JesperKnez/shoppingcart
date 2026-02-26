package managers;

import menus.BaseMenu;
import menus.MainMenu;
import menus.MenuType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class NavigationManager
{
    private final Stack<BaseMenu> menuStack = new Stack<>(); // Functions like a breadcrumb
    private Map<MenuType, BaseMenu> menuMap = new HashMap<>();

    public NavigationManager(Map<MenuType, BaseMenu> menuMap)
    {
        this.menuMap = menuMap;
    }


    public void start()
    {
        menuStack.push(this.menuMap.get(MenuType.MAINMENU));

        while (!menuStack.isEmpty()) {
            menuStack.peek().show();
        }
    }

    public void goBack()
    {
        menuStack.pop();
    }

    public void goTo(MenuType menuType)
    {
        menuStack.push(this.menuMap.get(menuType));
    }
}

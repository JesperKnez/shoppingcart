package menus;

import managers.NavigationManager;

public abstract class BaseMenu
{
    protected String menuTitle;
    protected NavigationManager navigationManager;

    public BaseMenu(String title)
    {
        this.menuTitle = title;
    }


    public abstract void show();

    public void setNavigationManager(NavigationManager navigationManager)
    {
        this.navigationManager = navigationManager;
    }

    protected void printMenuTitle()
    {
        IO.println("---->" + this.menuTitle + "<----");
    }
}

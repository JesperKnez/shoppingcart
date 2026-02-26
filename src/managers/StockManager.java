package managers;

import java.util.HashMap;
import java.util.Map;

public class StockManager
{
    private final Map<Integer, Integer> stock = new HashMap<>();

    public void addStock(int productId, int amount)
    {
        int current = stock.getOrDefault(productId, 0);
        stock.put(productId, current + amount);
    }

    public int getStock(int productId)
    {
        return stock.getOrDefault(productId, 0);
    }

    public void removeStock(int productId, int amount)
    {
        int current = stock.getOrDefault(productId, 0);
        stock.put(productId, current - amount);
    }

    public void removeItemFromStock(int productId)
    {
        stock.remove(productId);
    }
}

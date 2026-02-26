package managers.products;

public class Product
{
    private int id;
    private String name;
    private float price;
    private boolean hasDiscountedPrice = false;
    private float discountedPrice;
    private int discountPercentage;
    private int bulkThreshold;
    private int bulkDiscountPercentage;

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public float getPrice()
    {
        return price;
    }

    public void setPrice(float price)
    {
        this.price = Math.abs(price);
    }

    public int getDiscountPercentage()
    {
        return discountPercentage;
    }

    public void setDiscountPercentage(int discountPercentage)
    {
        this.discountPercentage = Math.clamp(discountPercentage, 0, 100);
    }

    public int getId()
    {
        return id;
    }

    public int getBulkThreshold()
    {
        return bulkThreshold;
    }

    public void setBulkThreshold(int bulkThreshold)
    {
        this.bulkThreshold = Math.abs(bulkThreshold);
    }

    public int getBulkDiscountPercentage()
    {
        return bulkDiscountPercentage;
    }

    public void setBulkDiscountPercentage(int bulkDiscountPercentage)
    {
        this.bulkDiscountPercentage = Math.clamp(bulkDiscountPercentage, 0, 100);

    }

    public float getDiscountedPrice()
    {
        return discountedPrice;
    }

    public void setDiscountedPrice(float discountedPrice)
    {
        if (discountedPrice < this.price) {
            this.discountedPrice = discountedPrice;
            this.hasDiscountedPrice = discountedPrice != 0;
        } else {
            IO.println("Discounted price should be lower than standard price!");
        }
    }

    public Product(int id, String name, float price)
    {
        this.id = id;
        this.name = name;
        this.price = price;
    }

}

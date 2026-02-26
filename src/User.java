public class User
{
    private int id;

    public int getId()
    {
        return id;
    }

    private String username;

    public String getUsername()
    {
        return username;
    }

    private final String passwordHashed;

    public String getPasswordHashed()
    {
        return passwordHashed;
    }

    private boolean isAdminUser;

    public boolean isAdminUser()
    {
        return isAdminUser;
    }

    public User(int id, String name, String passwordHashed)
    {
        this.id = id;
        this.username = name;
        this.passwordHashed = passwordHashed;
    }
}

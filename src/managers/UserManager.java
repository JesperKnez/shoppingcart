package managers;

public class UserManager
{

    public int hashPassword(String password)
    {
        int passwordHash = Integer.parseInt(password);
        for (int i = 0; i < password.length(); i++) {
            passwordHash = passwordHash * 7919 + password.charAt(i);
        }

        return passwordHash;
    }
}

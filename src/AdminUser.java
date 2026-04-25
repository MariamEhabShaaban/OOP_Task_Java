public class AdminUser extends User {

    public AdminUser(String name) {
        super(name);
    }

    @Override
    public boolean isAdmin() {
        return true;
    }
}
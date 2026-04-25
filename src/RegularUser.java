public class RegularUser extends User {

    public RegularUser(String name) {
        super(name);
    }

    @Override
    public boolean isAdmin() {
        return false;
    }
}
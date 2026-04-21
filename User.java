package Assignment02;

abstract class User extends SystemEntity {

    protected String name;
    protected String email;

    public User(String name, String email) {
        super();
        this.name = name;
        this.email = email;
    }

    public abstract void performRole();
}

package Assignment02;

public class Admin extends User implements Approvable {

    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public void approve(Listing l) {
        l.setApproved(true);
    }

    public void remove(Listing l) {
        l.setApproved(false);
    }

    @Override
    public void performRole() {
        System.out.println("Admin controlling system...");
    }

    @Override
    public void display() {
        System.out.println("Admin: " + name);
    }
}
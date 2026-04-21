package Assignment02;

public abstract class Listing extends SystemEntity {

    protected Vehicle vehicle;
    protected boolean approved;

    public Listing(Vehicle v) {
        this.vehicle = v;
    }

    public void setApproved(boolean status) {
        this.approved = status;
    }
}

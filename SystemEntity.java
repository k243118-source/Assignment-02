package Assignment02;

abstract class SystemEntity {

    protected final int id;
    static int counter = 1000;

    public SystemEntity() {
        this.id = counter++;
    }

    public int getId() {
        return id;
    }

    public abstract void display();
}

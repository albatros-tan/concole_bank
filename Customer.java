public class Customer {
    private int id;
    private String fullName;

    Customer(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public String getFullName() {
        return this.fullName;
    }

    public int getId() {
        return this.id;
    }

    public void printCustomer() {
        System.out.println(getId() + ": " + getFullName());
    }

}
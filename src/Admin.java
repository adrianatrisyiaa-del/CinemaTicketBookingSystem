public class Admin extends User {

    public Admin(String userID, String name) {
        super(userID, name);
    }

    public void displayAdminInfo() {
        System.out.println("Admin Name: " + name);
    }
}
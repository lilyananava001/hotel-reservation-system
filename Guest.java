
// This class stores info about each hotel guest
public class Guest {

    // This stores the guest's name, phone number, and email
    private String name;
    private String phoneNumber;
    private String email;

    // Creates a guest using their personal info
    public Guest(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Returns the guest's name
    public String getName() {
        return name;
    }

    // Returns the guest's phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Returns the guest's email
    public String getEmail() {
        return email;
    }
}

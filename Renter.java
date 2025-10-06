package project1;

public class Renter {
    private String id;
    private String name;
    private String licenseNumber;
    private String phone;
    private String email;
    
    public Renter(String id, String name, String licenseNumber, String phone, String email) {
        this.id = id;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.phone = phone;
        this.email = email;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Renter) {
            Renter other = (Renter) obj;
            return this.id.equals(other.id);
        }
        return false;
    }
    
    @Override
    public String toString() {
        return name + " (" + licenseNumber + ")";
    }
}
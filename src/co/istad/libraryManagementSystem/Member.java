package co.istad.libraryManagementSystem;

public class Member {
    protected static int nextId = 1;

    private int id;
    private String name;
    private String gender;
    private String phoneNumber;

    public Member() {
        this.id = nextId++;
    }

    public Member(String name, String gender, String phoneNumber) {
        this.id = nextId++;
        this.name = name;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
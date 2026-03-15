package hotel.nexus.model;

public class Guest {

    private int id;
    private String name;
    private String surname;
    private String nationalId;
    private String phone;
    private String email;

    public Guest() {}

    public Guest(String name, String surname, String nationalId, String phone, String email) {
        this.name = name;
        this.surname = surname;
        this.nationalId = nationalId;
        this.phone = phone;
        this.email = email;
    }

    // getters and setters

    public int getId() {return id;}
    public String getName() {return name;}
    public String getSurname() {return surname;}
    public String getNationalId() {return nationalId;}
    public String getPhone() {return phone;}
    public String getEmail() {return email;}

    public void setId(int id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setSurname(String surname) {this.surname = surname;}
    public void setNationalId(String nationalId) {this.nationalId = nationalId;}
    public void setPhone(String phone) {this.phone = phone;}
    public void setEmail(String email) {this.email = email;}
}
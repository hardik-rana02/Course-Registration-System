// User.java - Base class for all users
public abstract class User {
    protected String username;
    protected String password;
    protected String firstName;
    protected String lastName;
    
    public User(String username, String password, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    public String getUsername() { return username; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
    
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
}

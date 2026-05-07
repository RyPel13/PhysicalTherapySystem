/**
 * Represents a person with basic identifying and contact information.
 */
public class Person {

    private static int nextId = 1; // shared across all Person instances

    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private long phoneNumber;
    private final int id; // final — ID should never change once assigned

    /**
     * Constructs a Person with the specified attributes.
     * Age must be between 5 and 100, otherwise it defaults to 0.
     * ID is automatically assigned and guaranteed to be unique.
     *
     * @param firstName the person's first name
     * @param lastName the person's last name
     * @param age   the person's age (valid range: 5–100)
     * @param email the person's email address
     */
    public Person(String firstName, String lastName, int age, String email, long phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = (age >= 5 && age <= 100) ? age : 0; // Ternary Operator
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.id = nextId++; // assign current value then increment for next person 
    }

 // ── Getters ───────────────────────────────────────────────────────────────
    /**
     * Returns the person's first name.
     *
     * @return the first name
     */
    public String getfirstName() {return firstName;}

    /**
     * Returns the person's last name.
     *
     * @return the last name
     */
    public String getlastName() {return lastName;}

    /**
     * Returns the person's age.
     *
     * @return the age
     */
    public int getAge() {return age;}

    /**
     * Returns the person's email address.
     *
     * @return the email address
     */
    public String getEmail() {return email;}
    /**
     * Returns the person's phone number.
     *
     * @return the phone number
     */
    public long getPhoneNumber() {return phoneNumber;}

    /**
     * Returns the person's unique identifier.
     *
     * @return the id
     */
    public int getId() {return id;}

 // ── Setters ───────────────────────────────────────────────────────────────
    /**
     * Updates the person's first name.
     *
     * @param firstName the new first name
     */
    public void setfirstName(String firstName) {this.firstName = firstName;}

    /**
     * Updates the person's last name.
     *
     * @param lastName the new last name
     */
    public void setlastName(String lastName) {this.lastName = lastName;}

    /**
     * Updates the person's age if it falls within the valid range of 5 to 100.
     *
     * @param age the new age
     */
    public void setAge(int age) {if (age >= 5 && age <= 100) {this.age = age;}}

    /**
     * Updates the person's email address.
     *
     * @param email the new email address
     */
    public void setEmail(String email) {this.email = email;}
    
    /**
     * Updates the person's email address.
     *
     * @param email the new email address
     */
    public void setPhoneNumber(int phoneNumber) {this.phoneNumber = phoneNumber;}

    /**
     * Returns a string representation of the person
     * in the format "firstName, lastName, age, email, id".
     *
     * @return a formatted string representation
     */
 // ── ToString ───────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return firstName + ", " + lastName + ", " + age + ", " + email + ", " + phoneNumber + ", " + id;
    }
}
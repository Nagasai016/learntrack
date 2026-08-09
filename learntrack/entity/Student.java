package project_learntrack.com.airtribe.learntrack.entity;

import static project_learntrack.com.airtribe.learntrack.util.CommonUtil.getNextID;

public class Student {
    // id, firstName, lastName, email, batch, active
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String batch;
    private boolean active;

    public Student() {}

    public Student(String firstName, String lastName, String email, String batch, boolean active) {
        this(firstName, lastName, batch, active);
        this.email = email;
    }

    public Student(String firstName, String lastName, String batch, boolean active) {
        this.id = getNextID();
        this.firstName = firstName;
        this.lastName = lastName;
        this.batch = batch;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getBatch() {
        return batch;
    }
    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
}
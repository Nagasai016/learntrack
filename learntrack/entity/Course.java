package project_learntrack.com.airtribe.learntrack.entity;

import static project_learntrack.com.airtribe.learntrack.util.CommonUtil.getNextID;

public class  Course {
    // id,courseName, description, durationInWeeks, active
    private String id;
    private String courseName;
    private String description;
    private String durationInWeeks;
    private boolean active;

    public Course() {}

    public Course(String courseName, String description, String durationInWeeks, boolean active) {
        this.id = getNextID();
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDurationInWeeks() {
        return durationInWeeks;
    }
    public void setDurationInWeeks(String durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
}
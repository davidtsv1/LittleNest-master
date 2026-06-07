package com.example.littlenest.models;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String email;

    // Profile fields
    private String bio;
    private Integer budget;
    private String location;
    private String sleepSchedule;   // "Early Bird", "Night Owl", "Flexible"
    private String cleanliness;     // "Very Clean", "Clean", "Relaxed"
    private String noiseLevel;      // "Quiet", "Moderate", "Lively"
    private Boolean smokingOk;
    private Boolean petsOk;
    private String moveInDate;
    private boolean profileComplete;

    public User() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public Integer getBudget() { return budget; }
    public void setBudget(Integer budget) { this.budget = budget; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSleepSchedule() { return sleepSchedule; }
    public void setSleepSchedule(String sleepSchedule) { this.sleepSchedule = sleepSchedule; }

    public String getCleanliness() { return cleanliness; }
    public void setCleanliness(String cleanliness) { this.cleanliness = cleanliness; }

    public String getNoiseLevel() { return noiseLevel; }
    public void setNoiseLevel(String noiseLevel) { this.noiseLevel = noiseLevel; }

    public Boolean getSmokingOk() { return smokingOk; }
    public void setSmokingOk(Boolean smokingOk) { this.smokingOk = smokingOk; }

    public Boolean getPetsOk() { return petsOk; }
    public void setPetsOk(Boolean petsOk) { this.petsOk = petsOk; }

    public String getMoveInDate() { return moveInDate; }
    public void setMoveInDate(String moveInDate) { this.moveInDate = moveInDate; }

    public boolean isProfileComplete() { return profileComplete; }
    public void setProfileComplete(boolean profileComplete) { this.profileComplete = profileComplete; }
}

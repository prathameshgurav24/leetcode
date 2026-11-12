package stream1;

import java.time.LocalDate;
import java.util.List;

public class StaffMember {

    private int id;
    private String name;
    private String department;
    private String designation;
    private double salary;
    private int age;
    private String gender;
    private String city;
    private String country;
    private int experience;
    private String employmentType;
    private boolean active;
    private LocalDate joiningDate;
    private double performanceRating;
    private List<String> skills;

    public StaffMember(int id, String name, String department,
                       String designation, double salary, int age,
                       String gender, String city, String country,
                       int experience, String employmentType,
                       boolean active, LocalDate joiningDate,
                       double performanceRating, List<String> skills) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.age = age;
        this.gender = gender;
        this.city = city;
        this.country = country;
        this.experience = experience;
        this.employmentType = employmentType;
        this.active = active;
        this.joiningDate = joiningDate;
        this.performanceRating = performanceRating;
         this.skills = skills;
    }

    @Override
    public String toString() {
        return "StaffMember [id=" + id + ", name=" + name + ", department=" + department + ", designation="
                + designation + ", salary=" + salary + ", age=" + age + ", gender=" + gender + ", city=" + city
                + ", country=" + country + ", experience=" + experience + ", employmentType=" + employmentType
                + ", active=" + active + ", joiningDate=" + joiningDate + ", performanceRating=" + performanceRating
                + ", skills=" + skills + "]";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public int getExperience() {
        return experience;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public double getPerformanceRating() {
        return performanceRating;
    }

    public List<String> getSkills() {
    return skills;
}
    
}
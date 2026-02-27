package local.lyngberg.models;

import jakarta.persistence.*;

@Entity
@Table(name = "cats")
public class Cat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String breed;
    private int age;
    private String description;
    
    // Constructors, getters and setters
    public Cat() {}
    
    public Cat(String name, String breed, int age, String description) {
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.description = description;
    }
    
    // Getters and setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
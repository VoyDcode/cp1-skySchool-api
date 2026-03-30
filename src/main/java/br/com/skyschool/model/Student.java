package br.com.skyschool.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String course;

    @Column
    private Integer stars = 0;

    // Default constructor for JPA
    public Student() {}

    public Student(String name, String email, String course, Integer stars) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.stars = stars;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public Integer getStars() { return stars; }
    public void setStars(Integer stars) { this.stars = stars; }
}

package in.kiran.student;
 

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    private static final Integer PASS_MARK = 35; // Use Integer constant for comparison

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key should be Long

    private String name;
    private String email;
    
    // Updated to use the Integer wrapper class
    private Integer programming;
    private Integer dataStructures;
    private Integer algorithms;
    private Integer databases;
    private Integer networking;

    // Default No-Args Constructor (Required by JPA)
    public Student() {}

    // Constructor used by CommandLineRunner for data insertion
    public Student(Long id, String name, String email, Integer programming, Integer dataStructures, Integer algorithms, Integer databases, Integer networking) {
        this.name = name;
        this.email = email;
        this.programming = programming;
        this.dataStructures = dataStructures;
        this.algorithms = algorithms;
        this.databases = databases;
        this.networking = networking;
    }
    
    /**
     * Checks if the student passed all subjects (score >= 35).
     * Includes null checks, which is essential when using Wrapper classes.
     */
    public boolean isPassed() {
        // Must check if the Integer object is NOT null before accessing its value
        return programming != null && programming >= PASS_MARK && 
               dataStructures != null && dataStructures >= PASS_MARK && 
               algorithms != null && algorithms >= PASS_MARK && 
               databases != null && databases >= PASS_MARK && 
               networking != null && networking >= PASS_MARK;
    }

    // --- GETTERS (All return Integer or Long) ---

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getProgramming() { return programming; }
    public Integer getDataStructures() { return dataStructures; }
    public Integer getAlgorithms() { return algorithms; }
    public Integer getDatabases() { return databases; }
    public Integer getNetworking() { return networking; }
    
    // --- SETTERS (Omitted for brevity) ---
}
package in.kiran.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.kiran.repository.StudentRepository;
import in.kiran.service.EmailService;
import in.kiran.student.Student;

@RestController
@RequestMapping("/api/students")
public class EmailController {

    private final StudentRepository studentRepository;
    private final EmailService emailService;

    public EmailController(StudentRepository studentRepository, EmailService emailService) {
        this.studentRepository = studentRepository;
        this.emailService = emailService;
    }

    @PostMapping("/trigger-emails")
    public ResponseEntity<String> triggerWelcomeEmails() {
        
        Iterable<Student> students = studentRepository.findAll();
        int emailCount = 0;

        for (Student student : students) {
            
            // 1. Determine Result using the helper method in the Student entity
            String result = student.isPassed() ? "PASSED" : "FAILED";
            String subject = "Your Final Semester Result: " + result;
            
            // 2. Build detailed email body with all marks
            String body = buildEmailBody(student, result);
            
            // 3. Send the email
            try {
                emailService.sendSimpleEmail(student.getEmail(), subject, body); 
                emailCount++;
            } catch (Exception e) {
                System.err.println("Failed to send email to " + student.getEmail() + ": " + e.getMessage());
            }
        }

        return ResponseEntity.ok("Successfully processed " + emailCount + " student results emails.");
    }
    
    /**
     * Builds the detailed email content including all subject marks.
     */
    private String buildEmailBody(Student student, String result) {
        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(student.getName()).append(",\n\n");
        body.append("Your marks for the CSE semester are as follows:\n\n");
        
        // Detailed Marks Listing (using .get() methods which return Integer)
        body.append("Subject Marks:\n");
        body.append("------------------------------------------\n");
        // Using String.format for clean alignment in the email body
        body.append(String.format("%-20s : %s\n", "1. Programming", student.getProgramming()));
        body.append(String.format("%-20s : %s\n", "2. Data Structures", student.getDataStructures()));
        body.append(String.format("%-20s : %s\n", "3. Algorithms", student.getAlgorithms()));
        body.append(String.format("%-20s : %s\n", "4. Databases", student.getDatabases()));
        body.append(String.format("%-20s : %s\n", "5. Networking", student.getNetworking()));
        body.append("------------------------------------------\n\n");

        // Overall Status and Action
        body.append("Overall Status: **").append(result).append("**\n\n");
        
        if (result.equals("FAILED")) {
            body.append("⚠️ **IMPORTANT:** You have failed one or more subjects. Please contact the administration immediately to discuss re-examination options.");
        } else {
            body.append("🎉 **CONGRATULATIONS!** You have successfully passed all subjects this semester.");
        }
        
        return body.toString();
    }
}
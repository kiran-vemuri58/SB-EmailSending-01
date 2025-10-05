package in.kiran.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.kiran.repository.StudentRepository;
import in.kiran.student.Student;


@Component
public class StudentDataLoader implements CommandLineRunner {
	
	@Autowired
	private StudentRepository studentRepository;

	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		
		studentRepository.save(new Student(null, "Kiran", "kiranchowdary8888@gmail.com", 30, 85, 72, 91, 65));

		
		studentRepository.save(new Student(null, "Prem", "premvejju17@gmail.com", 88, 95, 78, 81, 70));

		studentRepository.save(new Student(null, "deepak", "saideepak905@gmail.com", 75, 68, 90, 62, 83));
        
        System.out.println("Initialized 3 students with static marks.");
	
	}
		
}

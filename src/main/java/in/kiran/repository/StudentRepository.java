package in.kiran.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.kiran.student.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

	<S extends Student> S save(S entity);
	
}

package in.in60minutes.service;

import java.util.List;

import org.springframework.stereotype.Repository;

import in.in60minutes.modal.Student;

@Repository
public interface StudentService {

	Student saveStudentDetailes(Student student);

	Student getStudentDetailes(Long id);

	void deletedByStudentId(Long id);

	List<Student> getAllStudents();

}

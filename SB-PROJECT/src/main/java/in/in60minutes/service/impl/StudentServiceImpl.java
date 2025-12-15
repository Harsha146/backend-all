package in.in60minutes.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.in60minutes.modal.Student;
import in.in60minutes.repository.StudentRepository;
import in.in60minutes.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired
	private StudentRepository repository;

	@Override
	public Student saveStudentDetailes(Student student) {
		Student s = repository.save(student);
		return s;
	}

	@Override
	public Student getStudentDetailes(Long id) {
		Student s = repository.findById(id).get();
		return s;
	}

	@Override
	public void deletedByStudentId(Long id) {
		repository.deleteById(id);
		System.out.println(id+" Successfully Deleted ...");
	}

	@Override
	public List<Student> getAllStudents() {
		List<Student> allStudents = repository.findAll();
		return allStudents;
	}

}

package in.in60minutes.scontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.in60minutes.modal.Student;
import in.in60minutes.service.StudentService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/api")
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@PostMapping("/save")
	public Student saveStudent(@RequestBody Student student) {
		return service.saveStudentDetailes(student);
	}
	
	@GetMapping("/{id}")
		public Student getByStudentID(@PathVariable Long id) {
			return service.getStudentDetailes(id);
	}
	
	@DeleteMapping("/{id}")
	public void deleteId(@PathVariable Long id) {
		service.deletedByStudentId(id);
	}
	
	@GetMapping("/all")
	public List<Student> getAll(){
		List<Student> s = service.getAllStudents();
		return s;
		
	}

}

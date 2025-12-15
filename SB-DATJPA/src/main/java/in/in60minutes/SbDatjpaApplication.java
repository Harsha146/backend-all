package in.in60minutes;

import in.in60minutes.entity.Student;
import in.in60minutes.repo.StudentRepo;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SbDatjpaApplication {

	public static void main(String[] args) {
		
		
	ConfigurableApplicationContext ctx = SpringApplication.run(SbDatjpaApplication.class, args);
	
	StudentRepo repo = ctx.getBean(StudentRepo.class);
	
	Student s = new Student(101,"Raju",23513l,"Male");
	Student s1 = new Student(102,"Harsha",113l,"Male");
	Student s2 = new Student(182,"Keerti",3165l,"Female");
	Student s3 = new Student(371,"Sekhar",9254l,"Male");
	Student s4 = new Student(942,"Divya",4313l,"Female");
	
	List<Student> students = Arrays.asList(s,s1,s2,s3,s4);
	repo.saveAll(students);
	
	}

}

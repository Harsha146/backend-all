package in.in60minutes.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student_tbl")
public class Student {
	
	@Id
	private int id;
	private String name;
	private Long studentRank;
	private String gender;
	
	public Student() {
		
	}
	
	public Student(int id, String name, Long studentRank, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.studentRank = studentRank;
		this.gender = gender;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getStudentRank() {
		return studentRank;
	}
	public void setStudentRank(Long studentRank) {
		this.studentRank = studentRank;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", studentRank=" + studentRank + ", gender=" + gender + "]";
	}
	
	

}

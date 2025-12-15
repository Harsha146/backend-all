package in.in60minutes.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import in.in60minutes.entity.Student;

public interface StudentRepo extends CrudRepository<Student, Integer> {
	
	public List<Student> findByGender(String gender);
	public List<Student> findByStudentRankGreaterThanEqual(Long studentRank);
	public List<Student> findByStudentRankLessThanEqual(Long studentRank);
	public List<Student> findByGenderAndStudentRankLessThanEqual(String gender,Long studentRank);
}

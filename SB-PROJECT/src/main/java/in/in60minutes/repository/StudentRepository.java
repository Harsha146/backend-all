package in.in60minutes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.in60minutes.modal.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}

package Repository;

import models.Student;

import java.util.List;

public interface StudentRepository {
    Student create(Student student);

    List<Student> findAll();

    Student findById(Long studentId);

    // CORRECCIÓN AQUÍ: El nombre debe ser findByDocumentNumber, no StudentRepository
    Student findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);

    Student StudentRepository(String documentNumber);

    boolean update(Student updatedStudent);

    boolean delete(Long studentId);

    int count();
}

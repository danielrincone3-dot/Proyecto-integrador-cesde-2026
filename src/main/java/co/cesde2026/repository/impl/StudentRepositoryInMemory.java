
package co.cesde2026.repository.impl;

import models.Student;
import Repository.StudentRepository;
import java.util.ArrayList;
import java.util.List;

public abstract class StudentRepositoryInMemory implements StudentRepository {

    private final List<Student> students;
    private Long nextStudentId;

    public StudentRepositoryInMemory() {
        this.students = new ArrayList<>();
        this.nextStudentId = 1L;
    }

    @Override
    public Student create(Student student) {
        if (student == null) return null;

        if (existsByDocumentNumber(student.getDocumentNumber())) {
            return null;
        }

        student.setStudentId(nextStudentId++);
        students.add(student);
        return student;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Student findById(Long studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }


    @Override
    public Student findByDocumentNumber(String documentNumber) {
        for (Student student : students) {
            if (student.getDocumentNumber().equals(documentNumber)) {
                return student;
            }
        }
        return null;
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        return findByDocumentNumber(documentNumber) != null;
    }

    @Override
    public Student StudentRepository(String documentNumber) {
        return null;
    }

    @Override
    public boolean update(Student updatedStudent) {

        return false;
    }

    @Override
    public boolean delete(Long studentId) {
        return students.removeIf(s -> s.getStudentId().equals(studentId));
    }


    }


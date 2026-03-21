package Repository;

import models.Teacher;
import java.util.List;

public interface TeacherRepository {
    Teacher create(Teacher teacher);
    List<Teacher> findAll();
    Teacher findById(Long teacherId);
    boolean update(Teacher updatedTeacher);
    boolean delete(Long teacherId);
    int count();
}

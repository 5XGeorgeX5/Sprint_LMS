package ai.sprints.lms.service;

import ai.sprints.lms.dto.StudentDto;
import ai.sprints.lms.entity.Course;
import ai.sprints.lms.entity.Student;
import ai.sprints.lms.repository.CourseRepository;
import ai.sprints.lms.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Student createStudent(StudentDto studentDto) {
        if (studentDto.getName() == null || studentDto.getEmail() == null || studentDto.getAge() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name, email, and age must not be null");
        }
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setAge(studentDto.getAge());
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student updateStudent(Integer id, StudentDto studentDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        if (studentDto.getName() != null) {
            student.setName(studentDto.getName());
        }
        if (studentDto.getEmail() != null) {
            student.setEmail(studentDto.getEmail());
        }
        if (studentDto.getAge() != null) {
            student.setAge(studentDto.getAge());
        }

        return studentRepository.save(student);
    }

    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    public void addCourseToStudent(Integer studentId, Integer courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Course not found"));

        student.getCourses().add(course);

        studentRepository.save(student);
    }
}
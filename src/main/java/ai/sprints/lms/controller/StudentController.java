package ai.sprints.lms.controller;

import ai.sprints.lms.dto.CourseIdDto;
import ai.sprints.lms.dto.StudentDto;
import ai.sprints.lms.entity.Student;
import ai.sprints.lms.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody StudentDto studentDto) {
        return studentService.createStudent(studentDto);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id, @RequestBody StudentDto studentDto) {
        return studentService.updateStudent(id, studentDto);
    }

    @PatchMapping("/{id}/add-course")
    public String AddCourseToStudent(@PathVariable Integer id, @RequestBody CourseIdDto courseIdDto) {
        studentService.addCourseToStudent(id, courseIdDto.getCourseId());
        return "Course added successfully";
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
    }
}

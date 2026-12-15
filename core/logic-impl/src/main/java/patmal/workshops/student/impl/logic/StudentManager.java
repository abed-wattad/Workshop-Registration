package patmal.workshops.student.impl.logic;

import patmal.workshops.api.model.Student;

import patmal.workshops.student.impl.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.commons.validator.routines.EmailValidator;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class StudentManager {
    private static final Logger LOG = LogManager.getLogger(StudentManager.class);
    private final RepositoryManager repository;
    
    @Autowired public StudentManager(RepositoryManager repository) { this.repository = repository;  }
    private IllegalArgumentException rejected(String message) { LOG.warn("Rejected operation: {}", message); return new IllegalArgumentException(message); }
    public Student createStudent(String id, String name, String email) {
        if (!EmailValidator.getInstance().isValid(email)) throw rejected("Invalid email address");
        if ((repository.findStudent(id) != null)) throw rejected("Duplicate student id: " + id);
        StudentImpl student = new StudentImpl(id, name, email);
        repository.saveStudent(student);
        LOG.info("Created student: {}", student.getId());
        return student;
    }
    public List<Student> getStudents() { return new ArrayList<>(repository.allStudents()); }
    public Student getStudent(String id) { return repository.findStudent(id); }
    public List<Student> getFreeStudents() {
        List<Student> result = new ArrayList<>();
        for (StudentImpl student : repository.allStudents()) {
            if (student.isFree()) result.add(student);
        }
        return result;
    }
}

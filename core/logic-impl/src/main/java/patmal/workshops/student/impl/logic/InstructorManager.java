package patmal.workshops.student.impl.logic;

import patmal.workshops.api.model.Instructor;
import patmal.workshops.api.model.Student;
import patmal.workshops.api.model.Workshop;

import patmal.workshops.student.impl.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.commons.validator.routines.EmailValidator;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class InstructorManager {
    private static final Logger LOG = LogManager.getLogger(InstructorManager.class);
    private final RepositoryManager repository;
    private final WorkshopManager workshopManager;
    @Autowired public InstructorManager(RepositoryManager repository, WorkshopManager workshops) { this.repository = repository; this.workshopManager = workshops; }
    private IllegalArgumentException rejected(String message) { LOG.warn("Rejected operation: {}", message); return new IllegalArgumentException(message); }
    public Instructor createInstructor(String id, String name, String email) {
        if (!EmailValidator.getInstance().isValid(email)) throw rejected("Invalid email address");
        if ((repository.findInstructor(id) != null)) throw rejected("Duplicate instructor id: " + id);
        InstructorImpl instructor = new InstructorImpl(id, name, email);
        repository.saveInstructor(instructor);
        LOG.info("Created instructor: {}", instructor.getId());
        return instructor;
    }
    public List<Instructor> getInstructors() { return new ArrayList<>(repository.allInstructors()); }
    public Instructor getInstructor(String id) { return repository.findInstructor(id); }
    public List<Student> getStudentsOfInstructor(String instructorId) {
        InstructorImpl instructor = repository.findInstructor(instructorId);
        if (instructor == null) return new ArrayList<>();
        List<Student> result = new ArrayList<>();
        for (Workshop workshop : instructor.getWorkshops()) {
            result.addAll(workshopManager.getStudentsOfWorkshop(workshop.getId()));
        }
        return result;
    }
}

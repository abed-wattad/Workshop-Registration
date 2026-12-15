package patmal.workshops.student.impl.logic;

import patmal.workshops.api.model.Instructor;
import patmal.workshops.api.model.Student;
import patmal.workshops.api.model.Workshop;

import patmal.workshops.student.impl.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class WorkshopManager {
    private static final Logger LOG = LogManager.getLogger(WorkshopManager.class);
    private final RepositoryManager repository;
    
    @Autowired public WorkshopManager(RepositoryManager repository) { this.repository = repository;  }
    private IllegalArgumentException rejected(String message) { LOG.warn("Rejected operation: {}", message); return new IllegalArgumentException(message); }
    public Workshop createWorkshop(String name, String description) {
        WorkshopImpl workshop = new WorkshopImpl(repository.nextWorkshopId(), name, description);
        repository.saveWorkshop(workshop);
        
        LOG.info("Created workshop: {}", workshop.getId());
        return workshop;
    }
    public void associateWorkshopWithInstructor(Instructor instructor, Workshop workshop) {
        // Ensure references actually belong to this system.
        if (!(instructor instanceof InstructorImpl) ||
            repository.findInstructor(instructor.getId()) != instructor ||
            !(workshop instanceof WorkshopImpl) ||
            repository.findWorkshop(workshop.getId()) != workshop) {
            throw rejected("Unknown instructor or workshop");
        }
        InstructorImpl newInstructor = (InstructorImpl) instructor;
        WorkshopImpl target = (WorkshopImpl) workshop;
        Instructor previous = target.getInstructor();
        if (previous == newInstructor) return;
        if (previous != null) ((InstructorImpl) previous).removeWorkshop(target);
        target.setInstructor(newInstructor);
        newInstructor.addWorkshop(target);
    }
    public List<Workshop> getWorkshops() { return new ArrayList<>(repository.allWorkshops()); }
    public Workshop getWorkshop(Integer id) { return repository.findWorkshop(id); }
    public List<Student> getStudentsOfWorkshop(Integer workshopId) {
        if (repository.findWorkshop(workshopId) == null) return new ArrayList<>();
        List<Student> result = new ArrayList<>();
        for (TeamImpl team : repository.allTeams()) {
            if (team.getWorkshop().getId().equals(workshopId)) result.addAll(team.getStudents());
        }
        return result;
    }
}

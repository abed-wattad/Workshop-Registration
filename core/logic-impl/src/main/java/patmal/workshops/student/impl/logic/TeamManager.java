package patmal.workshops.student.impl.logic;

import patmal.workshops.api.model.Instructor;
import patmal.workshops.api.model.Student;
import patmal.workshops.api.model.Team;
import patmal.workshops.api.model.Workshop;

import patmal.workshops.student.impl.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

@Component
public class TeamManager {
    private static final Logger LOG = LogManager.getLogger(TeamManager.class);
    private final RepositoryManager repository;
    private final InstructorManager instructorManager; private final int min, max, limit;
    @Autowired public TeamManager(RepositoryManager repository, InstructorManager instructors, @Value("${team.min-students:1}") int min, @Value("${team.max-students:3}") int max, @Value("${instructor.max-students:5}") int limit) { this.repository = repository; if (min < 1 || max < min || limit < min) throw new IllegalArgumentException("Invalid limits"); this.instructorManager = instructors; this.min = min; this.max = max; this.limit = limit; LOG.info("Team settings: min={}, max={}, instructor limit={}", min, max, limit); }
    private IllegalArgumentException rejected(String message) { LOG.warn("Rejected operation: {}", message); return new IllegalArgumentException(message); }
    public Team createTeam(String name, Workshop workshop, List<String> members) {
        if (!(workshop instanceof WorkshopImpl) || repository.findWorkshop(workshop.getId()) != workshop) {
            throw rejected("Unknown workshop");
        }
        if (members == null || members.size() < min || members.size() > max) throw rejected("Invalid team size");
        Instructor instructor = workshop.getInstructor();
        if (instructor == null) throw rejected("Workshop needs an instructor");
        if (instructorManager.getStudentsOfInstructor(instructor.getId()).size() + members.size() > limit)
            throw rejected("Instructor student limit exceeded");

        // Validate the entire team before changing students, teams, or the id counter.
        List<Student> chosen = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (String memberId : members) {
            if (!seen.add(memberId)) throw rejected("Duplicate team member: " + memberId);
            StudentImpl student = repository.findStudent(memberId);
            if (student == null) throw rejected("Unknown student: " + memberId);
            if (!student.isFree()) throw rejected("Student already in team: " + memberId);
            chosen.add(student);
        }

        TeamImpl team = new TeamImpl(repository.nextTeamId(), name, workshop, chosen);
        for (Student student : chosen) ((StudentImpl) student).setTeam(team);
        repository.saveTeam(team);
        
        LOG.info("Created team: {}", team.getId());
        return team;
    }
    public List<Team> getTeams() { return new ArrayList<>(repository.allTeams()); }
    public Team getTeam(Integer id) { return repository.findTeam(id); }
}

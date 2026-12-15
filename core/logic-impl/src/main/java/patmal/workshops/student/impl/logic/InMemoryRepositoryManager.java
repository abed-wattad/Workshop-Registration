package patmal.workshops.student.impl.logic;


import patmal.workshops.student.impl.model.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


@org.springframework.stereotype.Repository
public class InMemoryRepositoryManager implements RepositoryManager {
    private final Map<String, InstructorImpl> instructors = new LinkedHashMap<>();
    public InstructorImpl findInstructor(String id) { return instructors.get(id); }
    public List<InstructorImpl> allInstructors() { return new ArrayList<>(instructors.values()); }
    public void saveInstructor(InstructorImpl value) { instructors.put(value.getId(), value); }
    private final Map<String, StudentImpl> students = new LinkedHashMap<>();
    public StudentImpl findStudent(String id) { return students.get(id); }
    public List<StudentImpl> allStudents() { return new ArrayList<>(students.values()); }
    public void saveStudent(StudentImpl value) { students.put(value.getId(), value); }
    private final Map<Integer, WorkshopImpl> workshops = new LinkedHashMap<>();
    public WorkshopImpl findWorkshop(Integer id) { return workshops.get(id); }
    public List<WorkshopImpl> allWorkshops() { return new ArrayList<>(workshops.values()); }
    public void saveWorkshop(WorkshopImpl value) { workshops.put(value.getId(), value); }
    private final Map<Integer, TeamImpl> teams = new LinkedHashMap<>();
    public TeamImpl findTeam(Integer id) { return teams.get(id); }
    public List<TeamImpl> allTeams() { return new ArrayList<>(teams.values()); }
    public void saveTeam(TeamImpl value) { teams.put(value.getId(), value); }
    private int nextWorkshopId = 1;
    public int nextWorkshopId() { return nextWorkshopId++; }
    private int nextTeamId = 1;
    public int nextTeamId() { return nextTeamId++; }
}

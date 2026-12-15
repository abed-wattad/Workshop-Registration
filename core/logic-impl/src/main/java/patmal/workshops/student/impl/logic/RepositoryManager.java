package patmal.workshops.student.impl.logic;


import patmal.workshops.student.impl.model.*;
import java.util.List;


public interface RepositoryManager {
    InstructorImpl findInstructor(String id);
    List<InstructorImpl> allInstructors();
    void saveInstructor(InstructorImpl value);
    StudentImpl findStudent(String id);
    List<StudentImpl> allStudents();
    void saveStudent(StudentImpl value);
    WorkshopImpl findWorkshop(Integer id);
    List<WorkshopImpl> allWorkshops();
    void saveWorkshop(WorkshopImpl value);
    TeamImpl findTeam(Integer id);
    List<TeamImpl> allTeams();
    void saveTeam(TeamImpl value);
    int nextWorkshopId();
    int nextTeamId();
}

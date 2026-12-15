package patmal.workshops.student.impl.logic;

import patmal.workshops.api.logic.WorkshopSystem;
import patmal.workshops.api.model.Instructor;
import patmal.workshops.api.model.Student;
import patmal.workshops.api.model.Team;
import patmal.workshops.api.model.Workshop;

import patmal.workshops.student.impl.model.*;
import java.io.File;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public final class WorkshopSystemImpl implements WorkshopSystem {
    private final InstructorManager instructorManager;
    private final StudentManager studentManager;
    private final WorkshopManager workshopManager;
    private final TeamManager teamManager;
    private final CsvImporter csvImporter;
    private final JsonExporter jsonExporter;
    @Autowired public WorkshopSystemImpl(InstructorManager instructorManager, StudentManager studentManager, WorkshopManager workshopManager, TeamManager teamManager, CsvImporter csvImporter, JsonExporter jsonExporter) {
        this.instructorManager = instructorManager;
        this.studentManager = studentManager;
        this.workshopManager = workshopManager;
        this.teamManager = teamManager;
        this.csvImporter = csvImporter;
        this.jsonExporter = jsonExporter;
    }
    @Override public Instructor createInstructor(String id, String name, String email) { return instructorManager.createInstructor(id, name, email); }
    @Override public List<Instructor> getInstructors() { return instructorManager.getInstructors(); }
    @Override public Instructor getInstructor(String id) { return instructorManager.getInstructor(id); }
    @Override public List<Student> getStudentsOfInstructor(String instructorId) { return instructorManager.getStudentsOfInstructor(instructorId); }
    @Override public Student createStudent(String id, String name, String email) { return studentManager.createStudent(id, name, email); }
    @Override public List<Student> getStudents() { return studentManager.getStudents(); }
    @Override public Student getStudent(String id) { return studentManager.getStudent(id); }
    @Override public List<Student> getFreeStudents() { return studentManager.getFreeStudents(); }
    @Override public Workshop createWorkshop(String name, String description) { return workshopManager.createWorkshop(name, description); }
    @Override public void associateWorkshopWithInstructor(Instructor instructor, Workshop workshop) { workshopManager.associateWorkshopWithInstructor(instructor, workshop); }
    @Override public List<Workshop> getWorkshops() { return workshopManager.getWorkshops(); }
    @Override public Workshop getWorkshop(Integer id) { return workshopManager.getWorkshop(id); }
    @Override public List<Student> getStudentsOfWorkshop(Integer workshopId) { return workshopManager.getStudentsOfWorkshop(workshopId); }
    @Override public Team createTeam(String name, Workshop workshop, List<String> members) { return teamManager.createTeam(name, workshop, members); }
    @Override public List<Team> getTeams() { return teamManager.getTeams(); }
    @Override public Team getTeam(Integer id) { return teamManager.getTeam(id); }
    @Override public void exportInstructorsDataToJson(File file) { jsonExporter.instructors(file); }
    @Override public void exportStudentsDataToJson(File file) { jsonExporter.students(file); }
    @Override public void exportTeamsDataToJson(File file) { jsonExporter.teams(file); }
    @Override public List<Student> importStudentDataFromFile(File source) { return csvImporter.read(source); }
}

package org.example.service;

import org.example.dao.ClassroomDAO;
import org.example.entity.Classroom;

import java.util.List;

public class ClassroomService {
    private ClassroomDAO classroomDAO;

    public ClassroomService() {
        this.classroomDAO = ClassroomDAO.getInstance();
    }

    public List<Classroom> getAllClassrooms() {
        return classroomDAO.getAllClassrooms();
    }

    public Classroom getClassroomById(String classroomId) {
        return classroomDAO.getClassroomById(classroomId);
    }

    public boolean addClassroom(Classroom classroom) {
        return classroomDAO.addClassroom(classroom);
    }

    public boolean updateClassroom(Classroom classroom) {
        return classroomDAO.updateClassroom(classroom);
    }

    public boolean deleteClassroom(String classroomId) {
        return classroomDAO.deleteClassroom(classroomId);
    }
}

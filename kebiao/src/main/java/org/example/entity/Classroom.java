package org.example.entity;

public class Classroom {
    private String classroomId;
    private String building;
    private int capacity;
    private String equipment;

    public Classroom(String classroomId, String building, int capacity, String equipment) {
        this.classroomId = classroomId;
        this.building = building;
        this.capacity = capacity;
        this.equipment = equipment;
    }

    public String getClassroomId() { return classroomId; }
    public String getBuilding() { return building; }
    public int getCapacity() { return capacity; }
    public String getEquipment() { return equipment; }

    public void setBuilding(String building) { this.building = building; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setEquipment(String equipment) { this.equipment = equipment; }
}

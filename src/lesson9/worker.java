package lesson9;

public class worker {
    private String id;
    private String firstName;
    private String lastName;
    private  int salary;
    private  Specialty specialty;
    private  boolean AcademicEducation;



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public boolean isAcademicEducation() {
        return AcademicEducation;
    }

    public void setAcademicEducation(boolean academicEducation) {
        AcademicEducation = academicEducation;
    }

    public worker() {
    }

    public worker(String id, boolean academicEducation, Specialty specialty, int salary, String lastName, String firstName) {
        this.id = id;
        AcademicEducation = academicEducation;
        this.specialty = specialty;
        this.salary = salary;
        this.lastName = lastName;
        this.firstName = firstName;
    }
}

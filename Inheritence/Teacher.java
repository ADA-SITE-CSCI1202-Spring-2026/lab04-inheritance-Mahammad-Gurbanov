package Inheritence;
import java.util.ArrayList;
import java.util.List;


public class Teacher extends Person {

    private String department;
    private ArrayList<String> courses;

    public Teacher(String firstName, String lastName, String gender,
                   String department, ArrayList<String> courses){
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = new ArrayList<>(courses);
    }

    public Teacher(String department, ArrayList<String> courses){
        this.department = department;
        this.courses = new ArrayList<>(courses);
    }

    public String getDepartment(){
        return this.department;
    }

    public ArrayList<String> getCourses(){
        return this.courses;
    }

    public String getCourse(int index){
        return this.courses.get(index);
    }

    public void setDepartment(String newDepartment){
        this.department = newDepartment;
    }

    public void setCourses(ArrayList<String> newCourses){
        this.courses = new ArrayList<>(newCourses);
    }

    public void setCourse(String newCourse){
        this.courses.add(newCourse);
    }

    public String toString(){
        String repr = super.toString() + "\n" +
                "Department: " + this.department + "\n" +
                "Courses" + this.courses;
        return repr;
    }

    public boolean equals(Teacher otherT){
        return super.equals(otherT) &&
                this.department.equals(otherT.getDepartment()) &&
                this.courses.equals(otherT.getCourses());
    }

    public static void main(String[] args) {
        ArrayList<String> coureses = new ArrayList<>(List.of("CSC1", "CSC2"));
        Teacher t1 = new Teacher("A", "B", "Male", "CS", coureses);
        Teacher t2 = new Teacher("M", "B", "Male", "CS", coureses);
        System.out.println(t1.equals(t2));
        t1.setCourse("LLM");
        System.out.println(t1.getCourse(0));
        System.out.println(t1);
    }


}

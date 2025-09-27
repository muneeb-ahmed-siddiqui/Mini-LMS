package Faculty;
import Courses.Courses;
import java.lang.Cloneable;
import CourseList.CourseList;

public class Faculty implements Cloneable{
    private String name , speciality;
    private CourseList courselist;
    private Courses course;
    public Faculty(){
        this.name = " ";
        this.speciality = " ";
    }
    public Faculty(String n ,String s,CourseList cl){
        this.name = n;
        this.speciality = s;
        this.courselist = cl;
    }
    public Faculty(Faculty f){
        this.name = f.name;
        this.speciality = f.speciality;
        this.courselist = f.courselist;
    }
    public void setFacultyName(String n){
        this.name = n;
    }
    public void setFacultySpeciality(String s){
        this.speciality = s;
    }
    public String getFacultyName(){
        return name;
    }
    public String getFacultySpeciality(){
        return speciality;
    }
    public void assignCourse(Courses c){
        courselist.addCourse(c);
    }

@Override
    public String toString(){
        return "Faculty : \n Name : "+name+"\n Speciality : "+speciality+ " \n Course Assigned : "+course;
    }

    public Object clone() throws CloneNotSupportedException{
        return super.clone();
     }
}
    

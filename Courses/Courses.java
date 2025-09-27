package Courses;
import Faculty.Faculty;
import Students.Students;
import StudentList.StudentList;
public class Courses implements Cloneable{

    private String courseName, courseCode , courseType;
    private int creditHours;
    private Faculty faculty;
    private StudentList studentlist;
    private Students student;
     public Courses(){
        this.courseName = " ";
        this.courseCode = " ";
        this.creditHours = 0;
        this.courseType = " ";
     }
     public Courses(String coursename , String coursecode , int credithours, String ct, StudentList sl){
        this.courseName = coursename;
        this.courseCode = coursecode;
        this.creditHours = credithours;
        this.courseType = ct;
        this.studentlist = sl;
     }
     public Courses(Courses c){
        this.courseName = c.courseName;
        this.courseCode = c.courseCode;
        this.creditHours = c.creditHours;
        this.courseType = c.courseType;
        this.studentlist = c.studentlist;
     }
     public void setCourseName(String courseName){
        this.courseName = courseName;
     }
     
     public void setCourseCode(String courseCode){
        this.courseCode = courseCode;
     }
     public void setCreditHours(int creditHours){
        this.creditHours = creditHours;
     }
     public void setCourseType(String ct ){
      this.courseType = ct;
     }
     public String getCourseName(){
        return this.courseName;
     }
     public String getCourseCode(){
        return this.courseCode;
     }
     public int getCreditHours(){
        return this.creditHours;
     }
     public String getCourseType(){
      return this.courseType;
     }
    public void assignFaculty(Faculty f){
         if(this.getCourseType().equals(f.getFacultySpeciality())){
            this.faculty = f ;
            f.assignCourse(this);
            System.out.println(faculty.getFacultyName() +" is assigned to "+getCourseName());
            return;
         }
         else{
            System.out.println("Can't offer faculty for this course !");
         }
      }
    public void getEnrolledStudents(){
         for(Students s : studentlist.getStudentsList()){
            System.out.println(s);
         }
        }

@Override
     public String toString(){
        return "Faculty Name : "+faculty.getFacultyName()+" \n Course Name : "+courseName+"\n Course Code = "+courseCode+"\n Course Type :"+courseType+"\n Credit Hours :"+creditHours;
     }

     public Object clone() throws CloneNotSupportedException{
      return super.clone();
     }
     
}


package Students;
import CourseList.CourseList;
import Courses.Courses;

public class Students implements Cloneable{
     private String name , seatnumber;
     private CourseList courselist;

    public Students(){
        this.name  = " ";
        this.seatnumber = " ";
    }
    public Students(String name , String seatno,  CourseList cl)
    {
        this.name = name;
        this.seatnumber = seatno;
        this.courselist = cl;
    }
    public Students(Students s){
        this.name = s.name;
        this.seatnumber = s.seatnumber;
        this.courselist = s.courselist;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSeatnumber(String seatno){
        this.seatnumber = seatno;
    }
    public String getName(){
        return name;
    }
    public String getSeatnumber(){
        return seatnumber;
    }
    public void enrolledCourses(){
         for(Courses c : courselist.getCourseList()){
            System.out.println(c);
         }
    }

    public void dropCourse(Courses c){
        for(Courses cr : courselist.getCourseList()){
            if(cr.getCourseCode().equals(c.getCourseCode())){
                courselist.removeCourse(c);
                System.out.println(courselist);
                return ;
            }
        }
        System.out.println("Wrong Course Code !");

    }

@Override
    public String toString(){
        return "Name : "+name+"\nSeat Number : "+seatnumber;
    }

    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}

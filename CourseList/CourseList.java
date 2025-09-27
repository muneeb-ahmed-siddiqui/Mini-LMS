package CourseList;
import java.util.ArrayList;
import Courses.Courses;

public class CourseList implements Cloneable{

    private ArrayList<Courses> courselist;
    public CourseList(){
        courselist = new ArrayList<>();
    }
    public void setCourseList(int i ,Courses c)
    {
        courselist.set(i, c);
    }
    public void addCourse(Courses c)
    {

        for(Courses cr : courselist)
        {
            if(cr.getCourseCode().equalsIgnoreCase(c.getCourseCode()))
            {
                System.out.println("Course having course code "+cr.getCourseCode()+" already exists.");
                return;
            }
        }
                courselist.add(c);
                System.out.println("Course with course code  "+c.getCourseCode()+" added successfully.");
    }
    public void removeCourse(Courses c){
        for( Courses cr : courselist){
            if(cr.getCourseCode().equalsIgnoreCase(c.getCourseCode())){
                courselist.remove(cr);
                System.out.println("Course having course code "+cr.getCourseCode()+" removed successfully.");
                return;
            }
        }
            System.out.println("Course with course code  "+c.getCourseCode()+"  not exist.");
    }
    public void FindCourse(Courses c){
        for(Courses cr : courselist ){
            if(cr.getCourseCode().equalsIgnoreCase(c.getCourseCode())){
                System.out.println("Course Found ! \n");
                System.out.println(cr);
                return;
            }
        }
        
                System.out.println("Course not Found !");
    }
    public ArrayList<Courses> getCourseList(){
        return courselist;
    }

@Override
    public String toString(){
        return courselist.toString();
    }
    public Object clone() throws CloneNotSupportedException{
        CourseList newcourselist = (CourseList) super.clone();
        newcourselist.courselist = new ArrayList<>();
        for(Courses c : courselist){
            newcourselist.courselist.add((Courses) c.clone());
        }
        return newcourselist;

    }
}

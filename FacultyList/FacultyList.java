package FacultyList;
import Faculty.Faculty;
import CourseList.CourseList;
import java.util.ArrayList;

public class FacultyList implements Cloneable{
    private ArrayList<Faculty> facultylist;
    private Faculty faculty;
    private CourseList courselist;

    public FacultyList(){
        this.facultylist = new ArrayList<>();  
    }
    public void setFacultyList(int i , Faculty f){
        facultylist.set(i, f);
    }
    public ArrayList<Faculty> getFacultyList(){
        return this.facultylist;
    }
    public void addFaculty(Faculty f){
        for(Faculty fal : facultylist){
            if(fal.getFacultyName().equals(f.getFacultyName())){
                System.out.println(fal.getFacultyName()+" exist already.");
                return;
            }
        }
                facultylist.add(f);
                System.out.println(f.getFacultyName()+" successfully added in list");
    }
    public void removeFaculty(Faculty f){
        for(Faculty fal : facultylist){
            if(fal.getFacultyName().equals(f.getFacultyName())){
                facultylist.remove(f);
                System.out.println(f.getFacultyName()+" removed from the list.");
                return;
            }
        }
                System.out.println(f.getFacultyName()+" not exist in list.");
    }
    public void FindFaculty(Faculty f){
        for(Faculty fal : facultylist){
            if(fal.getFacultyName().equals(f.getFacultyName())){
                System.out.println("Faculty Found .");
                System.out.println(fal);
                return;
            }
        }
                System.out.println("Faculty not found !");
    }
@Override
    public String toString(){
        return facultylist.toString();
    }
    public Object clone() throws CloneNotSupportedException{
        FacultyList newfacultylist = (FacultyList) super.clone();
        newfacultylist.facultylist = new ArrayList<>();
        for(Faculty fal : facultylist){
            newfacultylist.facultylist.add((Faculty)fal.clone());
        }
        return newfacultylist;
    }

}

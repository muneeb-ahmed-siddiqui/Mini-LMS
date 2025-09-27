package StudentList;

import java.util.ArrayList;

import Students.Students;

public class StudentList implements Cloneable{
    private ArrayList<Students> studentlist;
    private Students students;
    public StudentList(){
        studentlist = new ArrayList<>();
    }
    public void addStudent(Students s)
    {
        for(Students st : studentlist)
        {
            if(st.getSeatnumber().equalsIgnoreCase(s.getSeatnumber()))
            {
                System.out.println("Student with seat number "+s.getSeatnumber()+" already enrolled.");
                return;
            }
        }
            studentlist.add(s);
            System.out.println("Student with seat number "+s.getSeatnumber()+" added successfully.");
    }
    public void removeStudent(Students s){
        for(Students st : studentlist)
        {
            if(st.getSeatnumber().equalsIgnoreCase(s.getSeatnumber())){
                studentlist.remove(st);
                System.out.println("Student having seat no "+st.getSeatnumber()+" removed successfully.");
                return ;
            }
        }
            System.out.println("Student with seat number "+s.getSeatnumber()+" not found.");
    }
    public void FindStudent(Students s)
    {
        for(Students st : studentlist)
        {
            if(st.getSeatnumber().equalsIgnoreCase(s.getSeatnumber()))
            {
                System.out.println("Student found ! .");
                System.out.println(st);
                return ;
            }
        }
        System.out.println("Student with seat number "+s.getSeatnumber()+" not found.");
    }
    public ArrayList<Students> getStudentsList(){
        return this.studentlist;
        }

    public void setStudentsList(int i , Students s){
        this.studentlist.set(i,s);
    }

@Override
    public String toString(){
       return studentlist.toString();
        
    }
    public Object clone() throws CloneNotSupportedException{
        StudentList newstudentlist = (StudentList) super.clone();
         newstudentlist.studentlist = new ArrayList<>();
         for(Students s : studentlist){
            newstudentlist.studentlist.add((Students) s.clone());
         }
         return newstudentlist;
    }
}

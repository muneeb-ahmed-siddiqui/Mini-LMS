

import CourseList.CourseList;
import Courses.Courses;
import Faculty.Faculty;
import StudentList.StudentList;
import Students.Students;

public class Main {
    public static void main(String[] args) {

        try {
             StudentList slist1 = new StudentList();
         CourseList clist1 = new CourseList();
         
         //Instances of Student Class
         Students s1 = new Students("Muneeb Ahmed Siddiqui", " B24110006111",clist1);
         Students s2 = new Students("Muhammad Zain Khan", " B24110006108",clist1);
         Students s3 = new Students("Mubashir Ali Ghori", " B24110006094",clist1);
         
         //Instances of Course Class
         Courses c1 = new Courses("Discrete Structures", "CS-358",3,"Logic Building",slist1);
         Courses c2 = new Courses("Object Oriented Programming", "CS-352",3,"Problem Solving",slist1);
         Courses c3 = new Courses("Digital Logic Design", "CS-354",3,"Logic Design",slist1);
         Courses c4 = new Courses("Linear Algebra", "CS-356",2,"Mathematical Operations",slist1);
         Courses c5 = new Courses("Ideology and Constitution", "CS-360",2,"General History",slist1);
         Courses c6 = new Courses("Communications and Presentation Skills","CS-362",2,"Communication Skills",slist1);
         //Instances of Faculty Class
         Faculty f1 = new Faculty("Maam Maryam Feroze","Logic Building",clist1);
         Faculty f2 = new Faculty("Maam Humera Tariq","Problem Solving",clist1);
         Faculty f3 = new Faculty("Sir Bari Ahmed","Logic Design",clist1);
         Faculty f4 = new Faculty("Sir Huzaifa","Mathematical Operations",clist1);
         Faculty f5 = new Faculty("Miss Mehrunisa","General History",clist1);
         Faculty f6 = new Faculty("Sir Sami ul Huda","Communication Skills",clist1);
        
         //Checking functions of Courses Class
         c1.assignFaculty(f1);
         c2.assignFaculty(f2);
         c3.assignFaculty(f3);
         c4.assignFaculty(f4);
         c5.assignFaculty(f5);
         c6.assignFaculty(f6);
         System.out.println(c2);
         
         //Checking functions of Faculty Class
         System.out.println(f3);    

         //checking student list functions 
         System.out.println("Students List : -------------------");
         slist1.addStudent(s1);
         slist1.addStudent(s2);
         slist1.addStudent(s3);
         StudentList slist2 = (StudentList) slist1.clone();
         System.out.println("Before Change");
         System.out.println(slist1);
         System.out.println(slist2);
         slist2.removeStudent(s3);
         System.out.println("After change :");
         System.out.println(slist1);
         System.out.println(slist2);
         


         // checking courselist functions 
         clist1.addCourse(c1);
         clist1.addCourse(c2);
         clist1.addCourse(c3);
         clist1.addCourse(c4);
         clist1.addCourse(c5);
         clist1.addCourse(c6);
         clist1.addCourse(c4);
         clist1.FindCourse(c1);
         clist1.removeCourse(c6);
         clist1.FindCourse(c6);
         //Checking CourseList 
         CourseList clist2 = (CourseList)clist1.clone();
         System.out.println("Before Change");
         System.out.println(clist1);
         System.out.println(clist2);
         clist2.removeCourse(c5);
         System.out.println("After change :");
         System.out.println(clist1);
         System.out.println(clist2);


         System.out.println("ENROLLED COURSES FOR STUDENTS :");
         s1.enrolledCourses();

         System.out.println("STUDENTS LIST ENROLLED IN A COURSE :");
         c1.getEnrolledStudents();
        } 
        
        catch (CloneNotSupportedException e ) {
            e.printStackTrace();
        }




         



         
       

    }
}

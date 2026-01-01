import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentInterface student1=new Student(28,"online");
        StudentInterface student2=new Student();

        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the Duration:");
        System.out.println("Enter the Course type:");
        String inputType=scanner.nextLine();
        student2.setCourseType(inputType);

        if(student1.getCourseType()=="online"){
            System.out.println("==STUDENT1==");
            OnlineCourseInterface onlineCourse=new OnlineCourse("7896",500,student1);//Know constructor
            student1.setOnlineCourse(onlineCourse);
            onlineCourse.enroll();
            System.out.println(student1.getOnlineCourse().getCourseId());
            System.out.println(student1.getOnlineCourse().getFee());
        }
        else{
            System.out.println("==STUDENT1==");
            OfflineCourseInterface offlineCourse=new OfflineCourse("4567",1000,student1);
            student1.setOfflineCourse(offlineCourse);
            offlineCourse.enroll();
            System.out.println(student1.getOfflineCourse().getCourseId());
            System.out.println(student1.getOfflineCourse().getFee());
        }
        if(student2.getCourseType()=="online"){
            System.out.println("==STUDENT2==");
            OnlineCourseInterface onlineCourse=new OnlineCourse("2345",500,student2);//Know constructor
            student2.setOnlineCourse(onlineCourse);
            onlineCourse.enroll();
            System.out.println(student2.getOnlineCourse().getCourseId());
            System.out.println(student2.getOnlineCourse().getFee());
        }
        else{
            System.out.println("==STUDENT2==");
            OfflineCourseInterface offlineCourse=new OfflineCourse("1234",1000,student2);
            student2.setOfflineCourse(offlineCourse);
            offlineCourse.enroll();
            System.out.println(student2.getOfflineCourse().getCourseId());
            System.out.println(student2.getOfflineCourse().getFee());
        }

    }
}
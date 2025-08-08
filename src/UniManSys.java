import java.sql.*;
import java.util.*;

class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/university";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class University_Management_System {

    private static Scanner sc = new Scanner(System.in);
    private static User_Service objuserService = new User_Service();
    private static Faculty_Service objfacultyService = new Faculty_Service();
    private static Student_Service objStudentService = new Student_Service();
    private static Faculty faculty = new Faculty();
    private static Student student = new Student();
    public static void main(String[] args) throws Exception {
        while (true) {
            try {
                System.out.println("\n------------ Welcome to the University Management System -----------");
                System.out.println(" 1. Admin Login.");
                System.out.println(" 2. Faculty Login.");
                System.out.println(" 3. Student Login.");
                System.out.println(" 4. User Registration.");
                System.out.println(" 5. Exit.");
                System.out.print("\nEnter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 : Admin_Login(); break;
                    case 2 : Faculty_Login(); break;
                    case 3 : Student_Login(); break;
                    case 4 : User_Registration(); break;
                    case 5 : System.out.println("Exiting..."); return;
                    default: System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Mismatched Enter Valid choice");
                sc.next();
            }
        }
    }

    private static void Admin_Login() throws Exception {

        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (objuserService.admin_login(username, password)) {
            System.out.println("Admin logged in successfully.");
            admin_Menu();
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    static void Faculty_Login() throws Exception{

        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (objuserService.faculty_login(username, password)) {
            System.out.println("\nFaculty logged in successfully.");
            faculty_Menu();
        } else {
            System.out.println("\nInvalid credentials. Please try again.");
        }
    } 
    
    static void Student_Login() throws Exception{

        System.out.print("Enter username : ");
        String username = sc.nextLine();
        System.out.print("Enter password : ");
        String password = sc.nextLine();

        if (objuserService.student_login(username, password)) {
            System.out.println("\nStudent logged in successfully.");
            student_Menu();
        } else {
            System.out.println("\nInvalid credentials. Please try again.");
        }
    }

    private static void User_Registration() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        System.out.println("Enter role (Faculty/Student/Admin) : ");
        String role = sc.nextLine();
        if (objuserService.registerUser(username, password, role)) {
            System.out.println("\nUser registered successfully.");
        } else {
            System.out.println("\nRegistration failed. Please try again.");
        }
    }

    private static void admin_Menu() throws Exception {
        try {
            while (true) {
                System.out.println("\n----------- Admin Menu ------------ ");
                System.out.println("1 : Faculty Management.");
                System.out.println("2 : Student Management.");
                System.out.println("3 : Log Out.");
                System.out.print("\nEnter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1  : admin_faculty_menu(); break;
                    case 2  : admin_student_menu(); break;
                    case 3  : System.out.println("Exiting...."); return;
                    default : System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Input mismatched Enter valid choice");
            sc.next();
        }
    }

    static void admin_faculty_menu() throws Exception{
        System.out.println("\n------- Faculty Management System --------");
        while(true){
            System.out.println("Enter : ");
            System.out.println("1.  Add Faculty");
            System.out.println("2.  Remove Faculty");
            System.out.println("3.  Update Faculty");
            System.out.println("4.  Check Faculty Details");
            System.out.println("5.  Log out");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch(choice){
                case 1  : add_Faculty(); break;
                case 2  : delete_Faculty(); break;
                case 3  : update_Faculty(); break;
                case 4  : check_Faculty_Details(); break;
                case 5  : System.out.println("Exiting...."); return;
                default : System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    static void admin_student_menu() throws Exception{
        System.out.println("\n--------- Student Management System ----------");
        while(true){
            System.out.println("Enter : ");
            System.out.println("1.  Add Student");
            System.out.println("2.  Remove Student");
            System.out.println("3.  Update Student");
            System.out.println("4.  Check Student Details");
            System.out.println("5.  Logout");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1  : add_Student(objStudentService); break;
                case 2  : delete_Student(objStudentService); break;
                case 3  : update_Student(objStudentService); break;
                case 4  : check_Student_Details(objStudentService); break;
                case 5  : System.out.println("Exiting...."); return;
                default : System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    static void faculty_Menu() throws Exception {
        try {
            while (true) {
                System.out.println("\n---------- Faculty Menu ----------");
                System.out.println("1. Show Course Details");
                System.out.println("2. Schedule Exam");
                System.out.println("3. Cancle Exam");
                System.out.println("4. Check if Exam exists on that particular date.");
                System.out.println("5. Check Exam Details");
                System.out.println("6. Add Result");                 
                System.out.println("7. Show Result");                 
                System.out.println("8. log out");
                System.out.print("\nEnter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 : faculty.showAllCourses(); break;
                    case 2 : schedule_Exam(); break;
                    case 3 : cancel_Exam(); break;
                    case 4 : exam_exists(); break;
                    case 5 : check_Exam_Details(); break;
                    case 6 : add_result(); break;
                    case 7 : result(); break;
                    case 8 : return; 
                    default: System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Input mismatched Enter valid choice");
            sc.next();
        }
    }

    static void student_Menu() throws Exception {
        try {
            while (true) {
                System.out.println("\n---------- Student Menu ----------");
                System.out.println("1. Show Course Details");
                System.out.println("2. Register for course");
                System.out.println("3. View Registered course");
                System.out.println("4. View Exam Schedule");
                System.out.println("5. View results");
                System.out.println("6. Drop Course");
                System.out.println("7. log out");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 : faculty.showAllCourses(); break;
                    case 2 : registerForCourse(); break;
                    case 3 : viewRegisteredCourses(); break;
                    case 4 : viewExamSchedule(); break;
                    case 5 : viewResults(); break;
                    case 6 : dropCourse();break; 
                    case 7 : return;
                    default: System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("\nInput mismatched Enter valid choice");
            sc.next();
        }
    }
    private static void schedule_Exam() throws Exception{
        try{
            System.out.println("------------ Enter Exam details ------------");
            System.out.print(" Course Id         : ");
            int course_id = sc.nextInt();sc.nextLine();
            System.out.print(" Date (YYYY-MM-DD) : ");
            String date = sc.nextLine();
            System.out.print(" Time (HH:MM:SS)   : ");
            String time = sc.nextLine();
            if (faculty.scheduleExam(course_id, date, time)) {
                System.out.println("Exam scheduled successfully.");
            } else {
                System.out.println("\nFailed to schedule Exam. Please try again.");
            }
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values"+e.getMessage());sc.nextLine();
        }
    }

    private static void cancel_Exam()throws Exception{
        try{
            System.out.print(" Course Id : ");
            int course_id = sc.nextInt();sc.nextLine();
            System.out.print(" Date (YYYY-MM-DD) : ");
            String date = sc.nextLine();
            if (faculty.deleteExam(course_id, date)) {
                return;
            } else {
                System.out.println("\nFailed to Delete exam. Please try again.");
            }
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values");
            sc.nextLine();
        }
    }

    static void exam_exists(){
        try{
            System.out.println("Enter : ");
            System.out.print("Course ID : ");
            int courseId = sc.nextInt();sc.nextLine();
            System.out.print("Date (YYYY-MM-DD) : ");
            String examDate = sc.nextLine();
            if(faculty.examExists(courseId,examDate)){
                System.out.println("Yes , there is exam of course id : "+courseId+" on date : "+examDate);
                return;
            }else{
                System.out.println("There is no exam of course id : "+courseId+" on date : "+examDate);
            }
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values");
            sc.nextLine();
        }
    }

    private static void check_Exam_Details()throws Exception{
        try{
            System.out.print("Enter : \n Course Id : ");
            int course_id = sc.nextInt();
            faculty.showExamDetails(course_id);
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values");
            sc.nextLine();
        }
    }

    static void add_result(){
        try{
            System.out.print("Enter : \n Course Id  : ");
            int course_id = sc.nextInt();
            System.out.print(" Student Id : ");
            int student_id = sc.nextInt();
            System.out.print(" Marks      : ");
            int marks = sc.nextInt();
            if(faculty.addResult(student_id, course_id, marks)){
                System.out.println("\nResult added successfully.");
            }else{
                System.out.println("\nFailed to add result.");
            }
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values");
            sc.nextLine();
        }
    }

    private static void result()throws Exception{        
        try{
            System.out.print("Enter : \n Course Id : ");
            int course_id = sc.nextInt();
            faculty.showResults(course_id);
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values");
            sc.nextLine();
        }
    }
    private static void registerForCourse()throws Exception{
        try{
            System.out.print("Enter : \n Student ID : ");
            int s_id = sc.nextInt();
            System.out.print(" Course ID : ");
            int course_id = sc.nextInt();
            if (student.registerForCourse(course_id,s_id)) {
                System.out.println("\nCourse registration completed successfully.");
            } else {
                return;
            }
        }catch(Exception e){
            System.out.println("\nInput mismatched Enter valid values"+e);
            sc.nextLine();
        }       
    }

    private static void viewRegisteredCourses()throws Exception{
        System.out.print("\nEnter: \n Student ID : ");
        int student_id = sc.nextInt();
        student.viewRegisteredCourses(student_id);
    }

    private static void viewExamSchedule()throws Exception{
        System.out.print("\nEnter: \n Student ID : ");
        int student_id = sc.nextInt();
        student.viewExamSchedule(student_id);
    }

    private static void viewResults()throws Exception{
        System.out.print("\nEnter: \n Student ID : ");
        int student_id = sc.nextInt();
        student.viewResults(student_id);
    }

    private static void  dropCourse()throws Exception{
        System.out.print("Enter course ID which you want to drop : ");
        int course_id = sc.nextInt();
        System.out.print(" Student ID : ");
        int student_id = sc.nextInt();
        student.dropCourse(course_id,student_id);
    }

    private static void add_Faculty()throws Exception {
        try {
            System.out.println("\n----------- Enter Faculty Details ------------ ");
            System.out.print("Enter :\nFaculty number: ");
            int faculty_Number = sc.nextInt();sc.nextLine();
            System.out.print("Name : ");
            String Name = sc.nextLine();
            System.out.print("Department : ");
            String Department = sc.nextLine();
            System.out.print("Subject : ");
            String Subject = sc.nextLine();
            System.out.print("Salary : ");
            long Salary = sc.nextInt();
            System.out.print("Age : ");
            int Age = sc.nextInt();
            System.out.print("Experience : ");
            int Experience = sc.nextInt();

            if (objfacultyService.add_Faculty(faculty_Number, Name, Department, Subject,Salary,Age ,Experience)) {
                System.out.println("\nFaculty added successfully.");
            } else {
                System.out.println("\nFailed to add Faculty. Please try again.");
            }
        } catch (InputMismatchException e) {
            System.out.println("\nInput mismatched Enter valid values");
            sc.next();
        }
    }

    private static void delete_Faculty()throws Exception {
        try {

            System.out.print("Enter faculty ID: ");
            int  faculty_ID = sc.nextInt();
            sc.nextLine(); // consume newline

            if (objfacultyService.delete_Faculty(faculty_ID)) {
                System.out.println("\nFaculty deleted successfully.");
            } else {
                System.out.println("\nFailed to delete Faculty. Please try again.");
            }
        } catch (InputMismatchException e) {
            System.out.println("\nInput mismatched Enter valid values");
            sc.next();
        }
    }

    private static void update_Faculty()throws Exception {
        try {
            System.out.print("\nEnter the ID of Faculty you want to update : ");
            int faculty_Number = sc.nextInt();sc.nextLine();
            System.out.println("\nEnter new : ");
            System.out.print("Name        : ");
            String Name = sc.nextLine();
            System.out.print("Department  : ");
            String Department = sc.nextLine();
            System.out.print("Subject     : ");
            String Subject = sc.nextLine();
            System.out.print("Salary      : ");
            long Salary = sc.nextInt();
            System.out.print("Age         : ");
            int Age = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Experience  : ");
            int Experience = sc.nextInt();

            if (objfacultyService.update_Faculty(faculty_Number, Name, Department, Subject,Salary,Age ,Experience)) {
                System.out.println("\nFaculty updated successfully.\n");
            } else {
                System.out.println("\nFailed to update` Faculty. Please try again.\n");
            }
            } catch (InputMismatchException e) {
            System.out.println("\nInput mismatched Enter valid values\n");
        }
    }   

    private static void check_Faculty_Details() throws Exception{
        System.out.print("Enter Faculty ID: ");
        int faculty_ID = sc.nextInt();
        sc.nextLine();

        Faculty faculty = objfacultyService.getFacultyDetails(faculty_ID);
        if (faculty != null) {
            System.out.println("\n\n------------ Faculty Details ------------  ");
            System.out.println("Faculty Number : " + faculty.getFaculty_ID());
            System.out.println("Name           : " + faculty.getName());
            System.out.println("Department     : " + faculty.getDepartment());
            System.out.println("Subject        : " + faculty.getSubject());
            System.out.println("Salary         : " + faculty.getSalary());
            System.out.println("Age            : " + faculty.getName());
            System.out.println("Experience     : " + faculty.getExperience());
            System.out.println();
        } else {
            System.out.println("\nFaculty not found.");
        }
    }

    private static void add_Student(Student_Service objStudent_Service)throws Exception {
        try {
            System.out.println("\n----------- Enter Student Details ------------ ");
            System.out.print(" Student ID         : ");
            int student_id = sc.nextInt();sc.nextLine();
            System.out.print(" Student name       : ");
            String name = sc.nextLine();
            System.out.print(" Department         : ");
            String department = sc.nextLine();
            System.out.print(" DOB (YYYY-MM-DD)   : ");
            String dob = sc.nextLine();
            System.out.print(" Email              : ");
            String email = sc.nextLine();
            System.out.print(" Mobile No          : ");
            String phone = sc.nextLine();
            System.out.print(" Address            : ");
            String address = sc.nextLine();
            System.out.print(" Year of enrollment : ");
            int year_of_enrollment = sc.nextInt();sc.nextLine();
            System.out.print(" GPA                : ");
            double gpa = sc.nextDouble();

            sc.nextLine(); // consume newline

            if (objStudent_Service.add_Student(student_id,name,department,dob,email,phone,address,year_of_enrollment,gpa )) {
                System.out.println("\nStudent added successfully.");
            } else {
                System.out.println("\nFailed to add Student. Please try again.");
            }
        } catch (InputMismatchException e) {
            System.out.println("\nInput mismatched. Enter valid values");
            sc.next();
        }
    }

    private static void delete_Student(Student_Service objStudent_Service) throws Exception{

            System.out.print("Enter Student ID to delete: ");
            int s_id = sc.nextInt();
            objStudent_Service.delete_Student(s_id);
    }

    private static void update_Student(Student_Service objStudent_Service) throws Exception{
        try {

            System.out.print("\n Student ID         : ");
            int student_id = sc.nextInt();sc.nextLine();
            System.out.print(" Student name       : ");
            String name = sc.nextLine();
            System.out.print(" Department         : ");
            String department = sc.nextLine();
            System.out.print(" DOB                : ");
            String dob = sc.nextLine();
            System.out.print(" Email              : ");
            String email = sc.nextLine();
            System.out.print(" Mobile No          : ");
            String phone = sc.nextLine();
            System.out.print(" Address            : ");
            String address = sc.nextLine();
            System.out.print(" Year of enrollment : ");
            int year_of_enrollment = sc.nextInt();sc.nextLine();
            System.out.print(" GPA                : ");
            double gpa = sc.nextDouble();

            if (objStudent_Service.update_Student(student_id,name,department,dob,email,phone,address,year_of_enrollment,gpa)) {
                System.out.println("\nStudent updated successfully.");
            } else {
                System.out.println("\nFailed to update student. Please try again.");
            }
        } catch (InputMismatchException e) {
            System.out.println("\nInput mismatched Enter valid values");
            sc.next();
        }
    }

    private static void check_Student_Details(Student_Service objStudent_Service)throws Exception {
        System.out.println("\n---------- Student Details ----------");
        objStudent_Service.display_student();
        System.out.println();
    }

}

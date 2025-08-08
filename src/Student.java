import java.util.*;
import java.sql.*;
public class Student {
    int student_id ; 
    String name ;
    String department;
    String dob ; 
    String email ; 
    String phone ; 
    String address ; 
    int year_of_enrollment ;
    double gpa;
    BST obj = new BST();
    Faculty faculty = new Faculty();

    public String toString(){
        return " Student ID : "+student_id+"\n Name : "+name+" \n Department : "+department+" \n DOB : "+dob+" \n Email : "
        +email+" Phone : "+phone+" \n Address : "+address+" \n Year of Enrollment : "+year_of_enrollment+"\n GPA : "+gpa;
    }

    public Student () {
        //add_student_from_table();
    }
    public Student(int student_id, String name, String department, String dob, String email, String phone, String address,
            int year_of_enrollment, double gpa) throws Exception{
        this.student_id = student_id;
        this.name = name;
        this.department = department;
        this.dob = dob;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.year_of_enrollment = year_of_enrollment;
        this.gpa = gpa;
    }

    public Boolean registerForCourse(int courseId,int s_id) throws Exception {
        if(faculty.studentExists(s_id)){
            if(courseExists(courseId)){
                if(!alreadyRegistered(s_id, courseId)){
                    String sql = "INSERT INTO course_registration (student_id, course_id) VALUES (?, ?)";
                    try (Connection conn = DatabaseConnection.getConnection();
                        PreparedStatement stmt = conn.prepareStatement(sql)) {
                            stmt.setInt(1, s_id);
                            stmt.setInt(2, courseId);
                            int rowsAffected = stmt.executeUpdate();
                            if (rowsAffected > 0) {
                                return true;
                            } else {
                                System.out.println("Failed to register the course or course not found.");return false;
                            }
                    } catch (SQLException e) {
                        e.printStackTrace();return false;
                    } 
                }else{
                    System.out.println("\nStudent with ID - "+s_id+ " have already registered for this course.");return false;
                }
            }else{
                System.out.println("Course with ID : " +courseId + " does not exists.");return false;
            }
        }else{
            System.out.println("Student not found.");
            return false;
        }
    }

    public boolean courseExists(int courseId) {
        String sql = "SELECT * FROM courses WHERE course_id = ? ";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();  
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alreadyRegistered(int studentId,int courseId) {
        String sql = "SELECT * FROM course_registration WHERE student_id = ? AND course_id = ? ";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();  
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void viewRegisteredCourses(int student_id) {
        String sql = "SELECT c.course_id, r.student_id, c.name,s.name FROM courses c " +
                     "JOIN course_registration r ON c.course_id = r.course_id " +
                     "JOIN students s ON r.student_id = s.student_id "+
                     "WHERE r.student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student_id);
            ResultSet rs = stmt.executeQuery();
            
            System.out.println("Registered Courses for Student ID: " + student_id);
            System.out.println("Course ID | Course Name | Student ID | Student Name");
            System.out.println("--------------------------------------");

            while (rs.next()) {
                int studentId = rs.getInt("student_id");
                int courseId = rs.getInt("course_id");
                String courseName = rs.getString("c.name");
                String studentName = rs.getString("s.name");

                System.out.println(courseId + " | " + courseName + " | " + studentId + " | " + studentName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewExamSchedule(int student_id) {
        String sql = "SELECT e.course_id,c.name, e.e_date, e.e_time FROM exams e " +
                     "JOIN course_registration r ON e.course_id = r.course_id " +
                     "JOIN courses c ON c.course_id = r.course_id "+
                     "WHERE r.student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student_id);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Exam Schedule for Student ID: " + student_id);
            System.out.println("Course ID | Course Name | Exam Date | Exam Time");
            System.out.println("----------------------------------");

            while (rs.next()) {
                int courseId = rs.getInt("course_id");
                String examDate = rs.getDate("e_date").toString();
                String examTime = rs.getTime("e_time").toString();
                String courseName = rs.getString("name");

                System.out.println(courseId + " | " + courseName + " | " + examDate + " | " + examTime);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewResults(int student_id) {
        String sql = "SELECT r.course_id, c.name, r.marks FROM results r " +
                     "JOIN courses c ON r.course_id = c.course_id " +
                     "WHERE r.student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student_id);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Results for Student ID: " + student_id);
            System.out.println("Course ID | Course Name | Marks");
            System.out.println("---------------------------------");

            while (rs.next()) {
                int courseId = rs.getInt("course_id");
                String courseName = rs.getString("name");
                int marks = rs.getInt("marks");

                System.out.println(courseId + " | " + courseName + " | " + marks);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean dropCourse(int courseId, int student_id) {
        String sql = "DELETE FROM course_registration WHERE student_id = ? AND course_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student_id);
            stmt.setInt(2, courseId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Successfully dropped Course with ID : " + courseId);return true;
            } else {
                System.out.println("Failed to drop the course or course not found.");return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();return false;
        }
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getYear_of_enrollment() {
        return year_of_enrollment;
    }

    public void setYear_of_enrollment(int year_of_enrollment) {
        this.year_of_enrollment = year_of_enrollment;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public BST getObj() {
        return obj;
    }

    public void setObj(BST obj) {
        this.obj = obj;
    }

    /*public void add_student_from_table() throws Exception{
        obj = new BST();
        String sql = "SELECt * FROM Students";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int s_id = rs.getInt(student_id);
                String newname = rs.getString(name);
                String newDepartment = rs.getString(department);
                String newDOB = rs.getString(dob);
                String newemail = rs.getString(email);
                String newPhone = rs.getString(phone);
                String newaddress = rs.getString(address);
                int newyear_of_enrollment = rs.getInt(year_of_enrollment);
                double newgpa = rs.getDouble((int) gpa);
                Student s=new Student(s_id, newname, newDepartment, newDOB, newemail, newPhone, newaddress, newyear_of_enrollment, newgpa);
                obj.insert(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } 
    }*/
}

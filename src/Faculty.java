import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Faculty {
    int faculty_ID;
    String Name;
    String Department;
    String Subject;
    long Salary;
    int Age ;
    int Experience;
    public Faculty(){

    }
    public Faculty(int faculty_ID, String name, String department, String subject, long salary, int age, int experience) {
        this.faculty_ID = faculty_ID;
        Name = name;
        Department = department;
        Subject = subject;
        Salary = salary;
        Age = age;
        Experience = experience;
    }

    public boolean scheduleExam(int courseId, String examDate, String examTime) {
        if (checkExamConflict(courseId, examDate, examTime)) {
            System.out.println("Conflict detected! The exam for this course conflicts with another scheduled exam.");
            return false;
        }

        String sql = "INSERT INTO exams (course_id, e_date, e_time) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql))
            {
            stmt.setInt(1, courseId);
            stmt.setString(2, examDate);
            stmt.setString(3, examTime);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true;
    }
    
    private boolean checkExamConflict(int courseId, String examDate, String examTime) {
        String sql = "SELECT * FROM exams WHERE course_id IN (SELECT course_id_2 FROM exam_conflicts WHERE course_id_1 = ?) OR course_id IN (SELECT course_id_1 FROM exam_conflicts WHERE course_id_2 = ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            stmt.setInt(2, courseId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String existingExamDate = rs.getDate("e_date").toString();
                String existingExamTime = rs.getTime("e_time").toString();
                if (existingExamDate.equals(examDate) && existingExamTime.equals(examTime)) {
                    return true;  
                }
            }
            return false; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }       
    
    public boolean deleteExam(int courseId, String examDate) {
        if (!examExists(courseId, examDate)) {
            System.out.println("No exam found for Course ID " + courseId + " on " + examDate);
            return false;
        }

        String sql = "DELETE FROM exams WHERE course_id = ? AND e_date = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            stmt.setString(2, examDate);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Exam deleted successfully.");
            } else {
                System.out.println("Failed to delete the exam.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true;
    }
    
    public boolean examExists(int courseId, String examDate) {
        String sql = "SELECT * FROM exams WHERE course_id = ? AND e_date = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            stmt.setString(2, examDate);
            ResultSet rs = stmt.executeQuery();
            return rs.next();  
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }   
    
    public boolean addResult(int studentId, int courseId, int marks) {
        try{
            if(studentExists(studentId)){
                if(student_course_registration_exits(studentId)){
                    String sql = "INSERT INTO results (student_id, course_id, marks) VALUES (?, ?, ?)";
                    Connection conn = DatabaseConnection.getConnection();
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setInt(1, studentId);
                    stmt.setInt(2, courseId);
                    stmt.setInt(3, marks);
                    stmt.executeUpdate();
                    return true;
                }else{
                    System.out.println("Student didn't enroll for this course.");return false;
                }   
            }else{
                System.out.println("Student not found.");
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public boolean studentExists(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ? ";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();  
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 

    public boolean student_course_registration_exits(int studentId) {
        String sql = "SELECT * FROM course_registration WHERE student_id = ? ";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();  
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }   

    public void showAllCourses() {
        String sql = "SELECT course_id, name, course_code, credits, semester, year FROM courses";
    
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
    
            // Check if there are any courses in the result set
            if (rs.next()) {
                // Print the courses header
                System.out.println("\nCourse ID | Course Name | Course Code | Credits | Semester | Year");
                System.out.println("-------------------------------------------------------------");
                int courseId_1 = rs.getInt("course_id");
                    String courseName_1 = rs.getString("name");
                    String courseCode_1 = rs.getString("course_code");
                    int credits_1 = rs.getInt("credits");
                    int semester_1 = rs.getInt("semester");
                    int year_1 = rs.getInt("year");
        
                    // Print each course detail
                    System.out.println(courseId_1 + " | " + courseName_1 + " | " + courseCode_1 + " | " + credits_1 + " | " + semester_1 + " | " + year_1);
                // Iterate over the result set
                while (rs.next()) {
                    int courseId = rs.getInt("course_id");
                    String courseName = rs.getString("name");
                    String courseCode = rs.getString("course_code");
                    int credits = rs.getInt("credits");
                    int semester = rs.getInt("semester");
                    int year = rs.getInt("year");
        
                    // Print each course detail
                    System.out.println(courseId + " | " + courseName + " | " + courseCode + " | " + credits + " | " + semester + " | " + year);
                }
            }else{
                System.out.println("No courses found.");
                return;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void showResults(int courseId) {
        String sql = "SELECT s.student_id, s.name, r.marks, c.name " +
                     "FROM students s " +
                     "JOIN results r ON s.student_id = r.student_id " +
                     "JOIN courses c ON r.course_id = c.course_id " +
                     "WHERE r.course_id = ? " +
                     "ORDER BY r.marks DESC";
    
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            ResultSet rs = stmt.executeQuery();    
            if (rs.next()) {
                // Print the results header
                System.out.println("Results for Course ID: " + courseId);
                System.out.println("Course Name | Student ID | Student Name | Marks");
                System.out.println("---------------------------------------------------");
                int studentId_1 = rs.getInt("student_id");
                String studentName_1 = rs.getString("s.name");
                int marks_1 = rs.getInt("marks");
                String courseName_1 = rs.getString("c.name");
    
                // Print each result
                System.out.println(courseName_1 + " | " + studentId_1 + " | " + studentName_1 + " | " + marks_1);
        
                // Iterate over the result set
                while (rs.next()) {
                    int studentId = rs.getInt("student_id");
                    String studentName = rs.getString("s.name");
                    int marks = rs.getInt("marks");
                    String courseName = rs.getString("c.name");
        
                    // Print each result
                    System.out.println(courseName + " | " + studentId + " | " + studentName + " | " + marks);
                }
            }else{
                System.out.println("No results found for Course ID: " + courseId);
                return;
            }           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean showExamDetails(int courseId) {
        String sql = "SELECT course_id,e_date, e_time " +
                     "FROM exams "+
                     "WHERE course_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            ResultSet rs = stmt.executeQuery();
            
            System.out.println("Exam Details for Course ID: " + courseId);
            System.out.println("Course ID | Exam Date | Exam Time");
            System.out.println("-----------------------------------");

            while (rs.next()) {
                String examDate = rs.getDate("e_date").toString();
                String examTime = rs.getTime("e_time").toString();
                //String courseName = rs.getString("name");

                System.out.println(courseId +" | " + examDate + " | " + examTime);
            }return true;
        } catch (SQLException e) {
            e.printStackTrace();return false;
        }
    }

    public int getFaculty_ID() {
        return faculty_ID;
    }

    public String getName() {
        return Name;
    }

    public String getDepartment() {        
        return Department;
    }

    public String getSubject() {
        return Subject;
    }

    public long getSalary() {
        return Salary;
    }

    public int getExperience() {
        return Experience;
    }
}

import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Connected to student_portal!");
            while (true) {
                System.out.println("\n=== Student Course & Grade Portal ===");
                System.out.println("1. View All Students");
                System.out.println("2. Add Student");
                System.out.println("3. View All Courses");
                System.out.println("4. Add Course");
                System.out.println("5. Enroll Student in Course");
                System.out.println("6. Assign / Update Grade");
                System.out.println("7. View Student Transcript & GPA");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> viewStudents(conn);
                    case 2 -> addStudent(conn);
                    case 3 -> viewCourses(conn);
                    case 4 -> addCourse(conn);
                    case 5 -> enrollStudent(conn);
                    case 6 -> assignGrade(conn);
                    case 7 -> viewTranscriptAndGPA(conn);
                    case 0 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void viewStudents(Connection conn) throws SQLException {
        String sql = "SELECT student_id, name, email, department FROM students";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Students ---");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        rs.getInt("student_id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("department"));
            }
        }
    }

    private static void addStudent(Connection conn) throws SQLException {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Department: ");
        String dept = sc.nextLine();

        String sql = "INSERT INTO students (name, email, department) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, dept);
            ps.executeUpdate();
            System.out.println("Student added.");
        }
    }

    private static void viewCourses(Connection conn) throws SQLException {
        String sql = "SELECT course_id, course_code, course_name, credits FROM courses";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Courses ---");
            while (rs.next()) {
                System.out.printf("%d | %s | %s (%d credits)%n",
                        rs.getInt("course_id"), rs.getString("course_code"),
                        rs.getString("course_name"), rs.getInt("credits"));
            }
        }
    }

    private static void addCourse(Connection conn) throws SQLException {
        System.out.print("Course Code (e.g., CSE3001): ");
        String code = sc.nextLine();
        System.out.print("Course Name: ");
        String name = sc.nextLine();
        System.out.print("Credits: ");
        int credits = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO courses (course_code, course_name, credits) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.setString(2, name);
            ps.setInt(3, credits);
            ps.executeUpdate();
            System.out.println("Course added.");
        }
    }

    private static void enrollStudent(Connection conn) throws SQLException {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());
        System.out.print("Course ID: ");
        int cid = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sid);
            ps.setInt(2, cid);
            ps.executeUpdate();
            System.out.println("Enrolled successfully.");
        }
    }

    private static void assignGrade(Connection conn) throws SQLException {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());
        System.out.print("Course ID: ");
        int cid = Integer.parseInt(sc.nextLine());
        System.out.print("Grade (e.g., S, A, B): ");
        String grade = sc.nextLine();
        System.out.print("Grade Points (e.g., 10.0, 9.0): ");
        double points = Double.parseDouble(sc.nextLine());

        String sql = "UPDATE enrollments SET grade = ?, grade_points = ? WHERE student_id = ? AND course_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, grade);
            ps.setDouble(2, points);
            ps.setInt(3, sid);
            ps.setInt(4, cid);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Grade updated." : "Enrollment not found.");
        }
    }

    private static void viewTranscriptAndGPA(Connection conn) throws SQLException {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());

        String sql = """
            SELECT c.course_code, c.course_name, c.credits, e.grade, e.grade_points
            FROM enrollments e
            JOIN courses c ON e.course_id = c.course_id
            WHERE e.student_id = ?
        """;
        double totalWeighted = 0;
        int totalCredits = 0;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sid);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n--- Transcript ---");
                while (rs.next()) {
                    String code = rs.getString("course_code");
                    String name = rs.getString("course_name");
                    int credits = rs.getInt("credits");
                    String grade = rs.getString("grade");
                    double gp = rs.getDouble("grade_points");
                    boolean hasGrade = !rs.wasNull();

                    System.out.printf("%s - %s (%d cr) | Grade: %s | Points: %s%n",
                            code, name, credits, grade != null ? grade : "N/A", hasGrade ? gp : "N/A");

                    if (hasGrade) {
                        totalWeighted += gp * credits;
                        totalCredits += credits;
                    }
                }
            }
        }
        if (totalCredits > 0) {
            System.out.printf("Weighted GPA: %.2f%n", totalWeighted / totalCredits);
        } else {
            System.out.println("No graded courses yet.");
        }
    }
}
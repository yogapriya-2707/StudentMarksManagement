import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Calculate grade
    static String calculateGrade(double average) {
        if (average >= 90) return "A";
        else if (average >= 75) return "B";
        else if (average >= 60) return "C";
        else if (average >= 50) return "D";
        else return "F";
    }
    // Add student
    static void addStudent() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Mark 1: ");
            int m1 = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Mark 2: ");
            int m2 = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Mark 3: ");
            int m3 = Integer.parseInt(sc.nextLine());
            if (m1 < 0 || m1 > 100 ||
                m2 < 0 || m2 > 100 ||
                m3 < 0 || m3 > 100) {
                System.out.println("Marks must be between 0 and 100!");
                return;
            }

            int total = m1 + m2 + m3;
            double avg = total / 3.0;
            String grade = calculateGrade(avg);

            String sql = "INSERT INTO students " +
                "(name, department, mark1, mark2, mark3, total, average, grade) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setInt(3, m1);
            ps.setInt(4, m2);
            ps.setInt(5, m3);
            ps.setInt(6, total);
            ps.setDouble(7, avg);
            ps.setString(8, grade);

            ps.executeUpdate();

            System.out.println("Student added successfully!");
            System.out.println("Total: " + total);
            System.out.printf("Average: %.2f%n", avg);
            System.out.println("Grade: " + grade);

        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // View all students
    static void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- STUDENT RECORDS ---");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Department: " + rs.getString("department") +
                    " | Total: " + rs.getInt("total") +
                    " | Average: " + rs.getDouble("average") +
                    " | Grade: " + rs.getString("grade")
                );
            }
        } 
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // Search student
    static void searchStudent() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "SELECT * FROM students WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Student Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Total: " + rs.getInt("total"));
                System.out.println("Average: " + rs.getDouble("average"));
                System.out.println("Grade: " + rs.getString("grade"));
            } 
            else {
                System.out.println("Student not found!");
            }
        } 
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // Update marks
    static void updateMarks() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new Mark 1: ");
            int m1 = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new Mark 2: ");
            int m2 = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new Mark 3: ");
            int m3 = Integer.parseInt(sc.nextLine());

            if (m1 < 0 || m1 > 100 ||
                m2 < 0 || m2 > 100 ||
                m3 < 0 || m3 > 100) {
                System.out.println("Marks must be between 0 and 100!");
                return;
            }

            int total = m1 + m2 + m3;
            double avg = total / 3.0;
            String grade = calculateGrade(avg);

            String sql = "UPDATE students SET mark1=?, mark2=?, " +
                "mark3=?, total=?, average=?, grade=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, m1);
            ps.setInt(2, m2);
            ps.setInt(3, m3);
            ps.setInt(4, total);
            ps.setDouble(5, avg);
            ps.setString(6, grade);
            ps.setInt(7, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student marks updated!");
                System.out.println("New Total: " + total);
                System.out.printf("New Average: %.2f%n", avg);
                System.out.println("New Grade: " + grade);
            } 
            else {
                System.out.println("Student not found!");
            }
        } 
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // Delete student
    static void deleteStudent() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM students WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } 
            else {
                System.out.println("Student not found!");
            }
        } 
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // Main menu
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT MARKS MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateMarks();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}


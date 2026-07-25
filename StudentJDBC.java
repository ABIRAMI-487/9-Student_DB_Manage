import java.sql.*;
import java.util.Scanner;

public class StudentJDBC {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "root"; // Change if needed

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            // Insert two records
            String insert = "INSERT INTO student VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(insert);

            for (int i = 1; i <= 2; i++) {
                System.out.println("Enter Student " + i + " Details");

                System.out.print("Roll No: ");
                int roll = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Department: ");
                String dept = sc.nextLine();

                System.out.print("Marks: ");
                int marks = sc.nextInt();

                ps.setInt(1, roll);
                ps.setString(2, name);
                ps.setString(3, dept);
                ps.setInt(4, marks);

                ps.executeUpdate();
            }

            System.out.println("\nRecords Inserted Successfully.");

            // Update
            System.out.print("\nEnter Roll No to Update: ");
            int roll = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int newMarks = sc.nextInt();

            String update = "UPDATE student SET marks=? WHERE rollno=?";
            ps = con.prepareStatement(update);
            ps.setInt(1, newMarks);
            ps.setInt(2, roll);
            ps.executeUpdate();

            System.out.println("Record Updated Successfully.");

            // Search
            System.out.print("\nEnter Roll No to Search: ");
            int searchRoll = sc.nextInt();

            String search = "SELECT * FROM student WHERE rollno=?";
            ps = con.prepareStatement(search);
            ps.setInt(1, searchRoll);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nStudent Details");
            if (rs.next()) {
                System.out.println("Roll No : " + rs.getInt("rollno"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Department : " + rs.getString("department"));
                System.out.println("Marks : " + rs.getInt("marks"));
            } else {
                System.out.println("Record Not Found");
            }

            // Display all records
            Statement st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM student");

            System.out.println("\nStudent Records");
            System.out.println("-------------------------------------------");
            System.out.println("Roll\tName\tDepartment\tMarks");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + "\t" +
                                   rs.getString(2) + "\t" +
                                   rs.getString(3) + "\t\t" +
                                   rs.getInt(4));
            }

            rs.close();
            st.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

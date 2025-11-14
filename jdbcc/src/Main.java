import java.sql.*;

public class Main {

    public static void main(String[] args) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");


            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/Muskan",
                    "root",
                    "@Jihancheol15"
            );


            Statement st = con.createStatement();


            String insertQuery = "INSERT INTO students (id, name) VALUES (1, 'Muskan')";
            st.executeUpdate(insertQuery);
            System.out.println("Data Inserted Successfully");


            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\nID   Name");
            System.out.println("------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String nm = rs.getString("name");
                System.out.println(id + "   " + nm);
            }


            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}


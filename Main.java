import java.sql.*;

public class Main {
    public static void main(String[] args) {
        //create(101, "Ms. X", "123", "FEMALE");
		//create(101,"ALI",35000,"CSE");
		//create(102,"Nazat",40000,"EEE");
		//create(103,"Rafi",30000,"BBA");
		
        //getAll();
        //getUser(101);
       //update(102, 48000);
        delete(102);
    }

    private static void create(int emp_id, String emp_name,int salary, String dept) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "ADNAN", "1111");
            PreparedStatement stmt = con.prepareStatement("insert into employee2(emp_id,emp_name,salary,dept) values (?, ?, ?, ?)");
            stmt.setInt(1, emp_id);
            stmt.setString(2, emp_name);
            stmt.setInt(3, salary);
            stmt.setString(4, dept);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Create Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void getAll() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "ADNAN", "1111");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from employee2");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getInt(3)+" "+rs.getString(4));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void getUser(int emp_id) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "ADNAN", "1111");
            PreparedStatement stmt = con.prepareStatement("select emp_id, emp_name, salary, dept from employee2 where emp_id = ?");
            stmt.setInt(1, emp_id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getInt(3) + "  " + rs.getString(4));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

     private static void update(int emp_id, int salary) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "ADNAN", "1111");
            PreparedStatement stmt = con.prepareStatement("update employee2 set salary = ? where emp_id = ?");
            stmt.setInt(1, salary);
            stmt.setInt(2, emp_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Update Successful!!!");
                getUser(emp_id);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void delete(int emp_id) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "ADNAN", "1111");
            PreparedStatement stmt = con.prepareStatement("delete from employee2 where emp_id = ?");
            stmt.setInt(1, emp_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Delete Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}  

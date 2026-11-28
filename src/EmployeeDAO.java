import java.sql.*;
import java.util.ArrayList;

public class EmployeeDAO {

    public boolean addEmployee(Employee emp) {

        String sql = "INSERT INTO emp (id,name,email,department,salary) VALUES(?, ?, ?, ?, ?)";

        try(Connection con = DBconnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
                ps.setInt(1,emp.getId());
                ps.setString(2,emp.getName());
                ps.setString(3,emp.getEmail());
                ps.setString(4,emp.getDepartment());
                ps.setDouble(5,emp.getSalary());

                return ps.executeUpdate() > 0 ;
        }
        catch (SQLException e){
            System.out.println("Error: "+e.getMessage());
            return false;
        }
    }

    public ArrayList<Employee> getAllEmployees() {
        ArrayList<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM emp";

        try(Connection con = DBconnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                ));
            }
        }
        catch (SQLException e){
            System.out.println("Error :"+e.getMessage());
        }

        return list;
    }

    public Employee getEmployeeById(int id) {

        String sql = "SELECT * FROM emp WHERE id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("department"),
                            rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }

    public boolean updateEmployee(int id, Employee emp) {
        String sql = "UPDATE emp SET name = ? , email = ?, department = ?, salary = ? WHERE id = ?";


        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());
            ps.setInt(5, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteEmployee(int id){
        String sql = "DELETE FROM emp WHERE id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    public ArrayList<Employee> searchByDepartment(String dept) {

        ArrayList<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM emp WHERE LOWER(department) = LOWER(?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dept);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("department"),
                            rs.getDouble("salary")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return list;
    }

    public ArrayList<Employee> getEmployeesSortedBySalary() {

        ArrayList<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM emp ORDER BY salary DESC";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return list;
    }
}

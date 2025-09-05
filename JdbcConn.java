import java.sql.*;

class JdbcConn{
    public static void main(String[] args){
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ptmt = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/vineet","root","mysql123");
            stmt = conn.createStatement();
            String sql = "Show tables;";
            System.out.println("Connection");
            // stmt.execute("create table students (RollNo int primary key,Name char(20) not null,Address varchar(30),Grade char(2));");
            System.out.println("Created");
            System.out.println("Table");
            stmt.execute(sql);
            rs = stmt.getResultSet();
            while(rs.next()){
                String tableName = rs.getString(1);
                System.out.println("Table Name: " + tableName);
            }
            // String insert = "insert into students values (?,?,?,?)";
            // ptmt = conn.prepareStatement(insert);
            // ptmt.setInt(1,1);
            // ptmt.setString(3,"Nangal Kalan");
            // ptmt.setString(2, "Vineet");
            // ptmt.setString(4,"A");
            // System.out.println("executed");
            // ptmt.executeUpdate();
            stmt.execute("Select * from Students;");
            
            rs = stmt.getResultSet();
            while(rs.next()){
                int Rollno = rs.getInt(1);
                String Name = rs.getString(2);
                String Address = rs.getString(3);
                String Grade = rs.getString(4);
                // System.out.println(rs.getString(0));
                System.out.println("Rollno : "+Rollno+" Name : "+Name+" Address : "+Address+" Grades : "+Grade);
            }

        }
        catch(SQLException e){
            System.out.println("SQL Exception: " + e.getMessage());
        }
        catch(ClassNotFoundException e){
            System.out.println("Class Not Found Exception: " + e.getMessage());
        }
        finally{
            try{
                if(rs != null) rs.close();
                if(stmt != null) stmt.close();
                if(ptmt != null) stmt.close();
                if(conn != null) conn.close();
            } catch(SQLException e){
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }
}

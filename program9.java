import java.sql.*;

class Program9 {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/database_name";
        String username = "root"; 
        String password = "1234";
        String query = "select * from students"; 

        
        // Class.forName("com.mysql.cj.jdbc.Driver");

        Connection conn = DriverManager.getConnection(url, username, password);
        System.out.println("Connection Established successfully");

        Statement st = conn.createStatement();


        ResultSet rs = st.executeQuery(query);

  
        while (rs.next()) {
            String name = rs.getString("name"); 
            System.out.println(name); 
        }

        st.close();
        conn.close();
    }
}
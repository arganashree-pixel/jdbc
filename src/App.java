import java.sql.*;

class App {
    public static void main(String[] args) throws Exception {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/school", 
            "root", "Mysql1");
            System.out.println("Connected Successfully");

            con.close();
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
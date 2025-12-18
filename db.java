import java.sql.*;

public class dbconnection
{
  public static Connection getconnection()
  {
    try
      {
        return DriverManager.getconnection("jdbc:mysql://localhost:3306/quizdb","root","password");
      }
    catch(Exception e)
      {
        e.printStackTrace();
      }
    return null;
  }
}

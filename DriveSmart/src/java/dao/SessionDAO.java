package dao;
import java.sql.*;
import java.util.*;
import bean.SessionBean;
public class SessionDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/drivesmart_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "";

    private static final String INSERT_TRAINING_SQL
            = "INSERT INTO Training_Sessions (student_name, branch_location, lesson_type, status) VALUES (?, ?, ?, ?);";

    private static final String SELECT_ALL_SESSION
            = "SELECT * FROM Training_Sessions order by branch_location asc;";

    public SessionDAO() {
    }
    
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);

        } catch (SQLException e) {
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void bookSession(SessionBean session) throws SQLException {
        try (
                Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(INSERT_TRAINING_SQL)) {
            preparedStatement.setString(1, session.getStudent_name());
            preparedStatement.setString(2, session.getBranch_location());
            preparedStatement.setString(3, session.getLesson_type());
            preparedStatement.setString(4, session.getStatus());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
    }
    
    public List<SessionBean> getAllSessions() {
        List<SessionBean> session = new ArrayList<>();

        try (
                Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_SESSION)) {
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                String name = rs.getString("student_name");
                String branch = rs.getString("branch_location");
                String lesson = rs.getString("lesson_type");
                String status = rs.getString("status");

                session.add(new SessionBean(name, branch, lesson, status));
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return session;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());

                Throwable t = ex.getCause();

                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}

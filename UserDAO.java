import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
    // 필드 선언
    private Connection con;
    private PreparedStatement pstmt;
    private ResultSet rs;

    // 드라이버 등록 (클래스 로딩 시 1회 실행)
    static {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // 메인 메서드 (테스트용)
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        // 테스트 예시:
        // UserDTO user = dao.select("soldesk");
        // if(user != null) System.out.println(user.getName());
    }

    // DB 연결 메서드
    public Connection getConnection() {
        try {
            String url = "jdbc:oracle:thin:@localhost:1521:xe"; 
            String user = "member"; 
            String password = "12345"; 

            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    // 자원 반납 (DML용: insert, update, delete)
    public void close(Connection con, PreparedStatement pstmt) {
        try {
            if (pstmt != null) pstmt.close();
            if (con != null) con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 자원 반납 (Query용: select)
    public void close(Connection con, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close(); // rs를 닫아야 함 (수정됨)
            if (pstmt != null) pstmt.close();
            if (con != null) con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT 메서드
    public UserDTO select(String userid) {
        UserDTO userDto = null;
        try {
            con = getConnection();
            String sql = "SELECT userid, name, password, age, email FROM usertbl WHERE userid=?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, userid);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                userDto = new UserDTO();
                userDto.setUserid(rs.getString("userid"));
                userDto.setName(rs.getString("name"));
                userDto.setPassword(rs.getString("password"));
                userDto.setAge(rs.getInt("age"));
                userDto.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt, rs);
        }
        return userDto;
    }

    // DELETE 메서드
    public int delete(String userid, String password) {
        int rows = 0;
        try {
            con = getConnection();
            String sql = "DELETE FROM usertbl WHERE userid = ? and password = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, userid);
            pstmt.setString(2, password);
            rows = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt);
        }
        return rows;
    }

    // UPDATE 메서드
    public int update(UserDTO updateDto) {
        int rows = 0;
        try {
            con = getConnection();
            String sql = "UPDATE usertbl SET email = ? WHERE userid = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, updateDto.getEmail());
            pstmt.setString(2, updateDto.getUserid());
            rows = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt);
        }
        return rows;
    }

    // INSERT 메서드
    public int insert(UserDTO insertDto) {
        int rows = 0;
        try {
            con = getConnection();
            String sql = "INSERT INTO usertbl(userid, name, password, age, email) VALUES (?,?,?,?,?)";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, insertDto.getUserid());
            pstmt.setString(2, insertDto.getName());
            pstmt.setString(3, insertDto.getPassword());
            pstmt.setInt(4, insertDto.getAge());
            pstmt.setString(5, insertDto.getEmail());
            rows = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt);
        }
        return rows;
    }

    public String getUserid() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUserid'");
    }

    public String getPassword() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPassword'");
    }

    public String getEmail() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEmail'");
    }

    public String getName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }
} // UserDAO class end
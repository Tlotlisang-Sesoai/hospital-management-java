import java.sql.*;

public class DatabaseManager {
    private Connection conn;

    public DatabaseManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_management", "root", "YOUR_PASSWORD");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // PATIENT CRUD
    public void insertPatient(String firstName, String lastName, String dob, String gender, String phone, String address, String admissionDate) {
        try {
            String sql = "INSERT INTO PATIENTS (FirstName, LastName, DOB, Gender, Phone, Address, AdmissionDate) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, dob);
            pst.setString(4, gender);
            pst.setString(5, phone);
            pst.setString(6, address);
            pst.setString(7, admissionDate);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllPatients() {
        try {
            String sql = "SELECT * FROM PATIENTS";
            Statement st = conn.createStatement();
            return st.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updatePatient(int patientId, String firstName, String lastName, String dob, String gender, String phone, String address, String admissionDate) {
        try {
            String sql = "UPDATE PATIENTS SET FirstName=?, LastName=?, DOB=?, Gender=?, Phone=?, Address=?, AdmissionDate=? WHERE PatientID=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, dob);
            pst.setString(4, gender);
            pst.setString(5, phone);
            pst.setString(6, address);
            pst.setString(7, admissionDate);
            pst.setInt(8, patientId);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletePatient(int patientId) {
        try {
            String sql = "DELETE FROM PATIENTS WHERE PatientID=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, patientId);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DOCTOR CRUD
    public void insertDoctor(String firstName, String lastName, String specialty, String phone, String email) {
        try {
            String sql = "INSERT INTO DOCTORS (FirstName, LastName, Specialty, Phone, Email) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, specialty);
            pst.setString(4, phone);
            pst.setString(5, email);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllDoctors() {
        try {
            String sql = "SELECT * FROM DOCTORS";
            Statement st = conn.createStatement();
            return st.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateDoctor(int doctorId, String firstName, String lastName, String specialty, String phone, String email) {
        try {
            String sql = "UPDATE DOCTORS SET FirstName=?, LastName=?, Specialty=?, Phone=?, Email=? WHERE DoctorID=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, specialty);
            pst.setString(4, phone);
            pst.setString(5, email);
            pst.setInt(6, doctorId);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteDoctor(int doctorId) {
        try {
            String sql = "DELETE FROM DOCTORS WHERE DoctorID=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, doctorId);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package com.hms.dao;

import java.sql.*;
import com.hms.connection.DBConnection;
import com.hms.model.Patient;

public class PatientDAO {

    // ➤ ADD PATIENT
    public void addPatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO patient(name, age, disease) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getDisease());

            ps.executeUpdate();
            System.out.println("✅ Patient Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ➤ VIEW ALL PATIENTS
    public void viewPatients() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM patient";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("disease")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ➤ UPDATE PATIENT
    public void updatePatient(int id, String name) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE patient SET name=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("✅ Patient Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ➤ DELETE PATIENT
    public void deletePatient(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM patient WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("✅ Patient Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
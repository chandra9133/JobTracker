
package com.jobtracker.dao;

import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jobtracker.model.Application;
import com.jobtracker.util.DBConnection;

public class ApplicationDAO {

    public boolean addApplication(Application app) {

        String sql = "INSERT INTO applications\r\n"
        		+ "(company_name, job_role, location, applied_date,\r\n"
        		+ " status, interview_date, job_description, notes)\r\n"
        		+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, app.getCompanyName());
            ps.setString(2, app.getJobRole());
            ps.setString(3, app.getLocation());
            ps.setDate(4, app.getAppliedDate());
            ps.setString(5, app.getStatus());
            ps.setDate(6, app.getInterviewDate());
            ps.setString(7, app.getJobDescription());
            ps.setString(8, app.getNotes());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public List<Application> getAllApplications() {

        List<Application> applications = new ArrayList<>();

        String sql = "SELECT * FROM applications ORDER BY id ASC";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return applications;
        }

        try (Connection connection = con;
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Application app = new Application();

                app.setId(rs.getInt("id"));
                app.setCompanyName(rs.getString("company_name"));
                app.setJobRole(rs.getString("job_role"));
                app.setLocation(rs.getString("location"));
                app.setAppliedDate(rs.getDate("applied_date"));
                app.setStatus(rs.getString("status"));
                app.setInterviewDate(rs.getDate("interview_date"));
                app.setJobDescription(rs.getString("job_description"));
                app.setNotes(rs.getString("notes"));

                applications.add(app);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return applications;
    }
    

public Application getApplicationById(int id) {

    String sql = "SELECT * FROM applications WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                Application app = new Application();

                app.setId(rs.getInt("id"));
                app.setCompanyName(rs.getString("company_name"));
                app.setJobRole(rs.getString("job_role"));
                app.setLocation(rs.getString("location"));
                app.setAppliedDate(rs.getDate("applied_date"));
                app.setStatus(rs.getString("status"));
                app.setInterviewDate(rs.getDate("interview_date"));
                app.setJobDescription(rs.getString("job_description"));
                app.setNotes(rs.getString("notes"));

                return app;
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

    

//public boolean updateApplicationStatus(int id, String status) {
//
//    String sql = "UPDATE applications SET status = ? WHERE id = ?";
//
//    Connection con = DBConnection.getConnection();
//
//    if (con == null) {
//        return false;
//    }
//    
//    try (Connection connection = con;
//         PreparedStatement ps = connection.prepareStatement(sql)) {
//
//        ps.setString(1, status);
//        ps.setInt(2, id);
//
//        int rows = ps.executeUpdate();
//
//        return rows > 0;
//
//    } catch (SQLException e) {
//        e.printStackTrace();
//    }
//
//    return false;
//}
    
    public boolean updateApplication(Application app) {

        String sql = "UPDATE applications SET "
                + "company_name = ?, "
                + "job_role = ?, "
                + "location = ?, "
                + "applied_date = ?, "
                + "status = ?, "
                + "interview_date = ?, "
                + "job_description = ?, "
                + "notes = ? "
                + "WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, app.getCompanyName());
            ps.setString(2, app.getJobRole());
            ps.setString(3, app.getLocation());
            ps.setDate(4, app.getAppliedDate());
            ps.setString(5, app.getStatus());
            ps.setDate(6, app.getInterviewDate());
            ps.setString(7, app.getJobDescription());
            ps.setString(8, app.getNotes());
            ps.setInt(9, app.getId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


public boolean deleteApplication(int id) {

    String sql = "DELETE FROM applications WHERE id = ?";

    Connection con = DBConnection.getConnection();

    if (con == null) {
        return false;
    }

    try (Connection connection = con;
         PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}


}

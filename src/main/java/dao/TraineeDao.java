package dao;

import db.DbConnection;
import model.Trainee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TraineeDao {

    public boolean addTrainee(Trainee trainee) {
        String sql = "INSERT INTO trainee (name,email,department,stipend) VALUES(?,?,?,?)";

        try (Connection conn = DbConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql);) {

            conn.setAutoCommit(false);

            ps.setString(1, trainee.getName());
            ps.setString(2, trainee.getEmail());
            ps.setString(3, trainee.getDepartment());
            ps.setDouble(4, trainee.getStipend());

            int rowsInserted = ps.executeUpdate();

            System.out.println("Rows inserted: " + rowsInserted);

            conn.commit();

            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Trainee> getAllTrainees() {

        List<Trainee> trainees = new ArrayList<>();
        String sql = "SELECT id, name, email, department, stipend FROM trainee";

        try (Connection conn = DbConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Trainee t = new Trainee();
                t.setId(rs.getInt("id"));
                t.setName(rs.getString("name"));
                t.setEmail(rs.getString("email"));
                t.setDepartment(rs.getString("department"));
                t.setStipend(rs.getDouble("stipend"));
                trainees.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trainees;
    }

    public Trainee getTraineeById(int id) {
        String sql = "SELECT id, name, email, department, stipend FROM trainee WHERE id = ?";
        try (Connection conn = DbConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Trainee t = new Trainee();

                    t.setId(rs.getInt("id"));
                    t.setName(rs.getString("name"));
                    t.setEmail(rs.getString("email"));
                    t.setDepartment(rs.getString("department"));
                    t.setStipend(rs.getDouble("stipend"));
                    return t;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateTrainee(int id, Trainee trainee) {
        String sql = "UPDATE trainee SET name = ?, email = ?, department = ?, stipend = ? WHERE id = ?";
        try (Connection conn = DbConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false); //  make sure it's same as addTrainee

            ps.setString(1, trainee.getName());
            ps.setString(2, trainee.getEmail());
            ps.setString(3, trainee.getDepartment());
            ps.setDouble(4, trainee.getStipend());
            ps.setInt(5, id);

            int rowsUpdated = ps.executeUpdate();
            System.out.println("Rows updated: " + rowsUpdated);

            conn.commit(); //  commit the changes
            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteTrainee(int id) {
        String sql = "DELETE FROM trainee WHERE id = ?";
        try (Connection conn = DbConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}


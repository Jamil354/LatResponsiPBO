/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author LENOVO
 */
import Database.DBConnection;
import Model.Candidate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class CandidateController {

    Connection conn = DBConnection.getConnection();

    public void insertData(Candidate c) {

        try {

            String query =
                    "INSERT INTO recruit "
                    + "(nama, path, writing, coding, "
                    + "interview, score, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, c.getNama());
            ps.setString(2, c.getPath());
            ps.setInt(3, c.getWriting());
            ps.setInt(4, c.getCoding());
            ps.setInt(5, c.getInterview());
            ps.setFloat(6, c.getScore());
            ps.setString(7, c.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    public void updateData(Candidate c) {

        try {

            String query =
                    "UPDATE recruit SET "
                    + "nama=?, "
                    + "path=?, "
                    + "writing=?, "
                    + "coding=?, "
                    + "interview=?, "
                    + "score=?, "
                    + "status=? "
                    + "WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, c.getNama());
            ps.setString(2, c.getPath());
            ps.setInt(3, c.getWriting());
            ps.setInt(4, c.getCoding());
            ps.setInt(5, c.getInterview());
            ps.setFloat(6, c.getScore());
            ps.setString(7, c.getStatus());
            ps.setInt(8, c.getId());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    public void deleteData(int id) {

        try {

            String query =
                    "DELETE FROM recruit WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    public void showData(JTable table) {

        DefaultTableModel model =
                new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Path");
        model.addColumn("Writing");
        model.addColumn("Coding");
        model.addColumn("Interview");
        model.addColumn("Score");
        model.addColumn("Status");

        try {

            String query =
                    "SELECT * FROM recruit";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("path"),
                    rs.getInt("writing"),
                    rs.getInt("coding"),
                    rs.getInt("interview"),
                    rs.getFloat("score"),
                    rs.getString("status")
                });

            }

            table.setModel(model);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}

package dao;

import database.DBConnection;
import model.Task;

import java.sql.*;
import java.util.ArrayList;

public class TaskDAO {

    // ================= ADD TASK =================

    public void addTask(Task task) {

        String sql = "INSERT INTO tasks(task,category,priority,status,dueDate) VALUES(?,?,?,?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, task.getTask());
            ps.setString(2, task.getCategory());
            ps.setString(3, task.getPriority());
            ps.setString(4, task.getStatus());
            ps.setString(5, task.getDueDate());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // ================= GET ALL TASKS =================

    public ArrayList<Task> getAllTasks() {

        ArrayList<Task> list = new ArrayList<>();

        String sql = "SELECT * FROM tasks ORDER BY id";

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Task task = new Task(
                        rs.getInt("id"),
                        rs.getString("task"),
                        rs.getString("category"),
                        rs.getString("priority"),
                        rs.getString("status"),
                        rs.getString("dueDate")
                );

                list.add(task);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;

    }

    // ================= DELETE TASK =================

    public void deleteTask(int id) {

        String sql = "DELETE FROM tasks WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // ================= COMPLETE TASK =================

    public void completeTask(int id) {

        String sql = "UPDATE tasks SET status=? WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, "Completed");
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // ================= UPDATE TASK =================

    public void updateTask(Task task) {

        String sql = """
                UPDATE tasks
                SET task=?,
                    category=?,
                    priority=?,
                    status=?,
                    dueDate=?
                WHERE id=?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, task.getTask());
            ps.setString(2, task.getCategory());
            ps.setString(3, task.getPriority());
            ps.setString(4, task.getStatus());
            ps.setString(5, task.getDueDate());
            ps.setInt(6, task.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // ================= SEARCH & FILTER TASKS =================

public ArrayList<Task> searchTasks(String keyword, String priority) {

    ArrayList<Task> list = new ArrayList<>();

    String sql;

    if (priority.equals("All")) {

        sql = "SELECT * FROM tasks WHERE task LIKE ? ORDER BY id";

    } else {

        sql = "SELECT * FROM tasks WHERE task LIKE ? AND priority=? ORDER BY id";

    }

    try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, "%" + keyword + "%");

        if (!priority.equals("All")) {
            ps.setString(2, priority);
        }

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            list.add(new Task(
                    rs.getInt("id"),
                    rs.getString("task"),
                    rs.getString("category"),
                    rs.getString("priority"),
                    rs.getString("status"),
                    rs.getString("dueDate")
            ));

        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;

}

}
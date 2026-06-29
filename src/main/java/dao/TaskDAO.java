package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Task;
import utility.DBConnection;

public class TaskDAO {
	public boolean addTask(Task task) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			
			String query="INSERT INTO tasks(user_id,task_name)VALUES(?,?) ";
			
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1, task.getUserId());
			ps.setString(2, task.getTaskName());
			
			int rowsInserted=ps.executeUpdate();
			if(rowsInserted>0) {
				status=true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public List<Task> getTaskByUserId(int userId){
		List<Task> taskList = new ArrayList<>();
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "SELECT * FROM tasks WHERE user_id=?";
			
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1, userId);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Task task = new Task();
				task.setId(rs.getInt("id"));
				task.setUserId(rs.getInt("user_id"));
				task.setTaskName(rs.getString("task_name"));
				taskList.add(task);
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
		return taskList;
		
	}
	
	public boolean deleteTask(int taskId) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "DELETE FROM tasks WHERE id=?";
			
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1, taskId);
			
			int rowsDeleted = ps.executeUpdate();
			if(rowsDeleted > 0) {
				status = true;
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

}

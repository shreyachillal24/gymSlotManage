package com.gym.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gym.database.Connect;
import com.gym.model.User;

public class UserDaoImp implements UserDao {
	Connection con = null;

	// Constructor
	public UserDaoImp() {
		con = Connect.getConnect();
	}

	// 1. Signup
	@Override
	public boolean signup(User u) {

		String query = "INSERT INTO USERS (NAME, EMAIL, PASSWORD, ROLE) VALUES (?, ?, ?, ?)";

		int res = 0;

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, u.getName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getRole());

			res = ps.executeUpdate();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return res > 0;
	}

	// 2. Login
	@Override
	public User login(String email, String password, String role) {

		String query = "SELECT * FROM USERS WHERE EMAIL = ? AND PASSWORD = ? AND ROLE = ?";

		User u = null;

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, email);
			ps.setString(2, password);
			ps.setString(3, role);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				u = new User();

				u.setUserId(rs.getInt("USER_ID"));
				u.setName(rs.getString("NAME"));
				u.setEmail(rs.getString("EMAIL"));
				u.setPassword(rs.getString("PASSWORD"));
				u.setRole(rs.getString("ROLE"));
				u.setCreatedAt(rs.getString("CREATED_AT"));
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return u;
	}

	// 3. View all members
	@Override
	public List<User> viewAllMembers() {

		String query = "SELECT * FROM USERS WHERE ROLE = 'MEMBER'";

		List<User> list = new ArrayList<>();

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				User u = new User();

				u.setUserId(rs.getInt("USER_ID"));
				u.setName(rs.getString("NAME"));
				u.setEmail(rs.getString("EMAIL"));
				u.setPassword(rs.getString("PASSWORD"));
				u.setRole(rs.getString("ROLE"));
				u.setCreatedAt(rs.getString("CREATED_AT"));

				list.add(u);
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	// 4. Search member by ID
	@Override
	public User searchById(int id) {

		String query = "SELECT * FROM USERS WHERE USER_ID = ? AND ROLE = 'MEMBER'";

		User u = null;

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				u = new User();

				u.setUserId(rs.getInt("USER_ID"));
				u.setName(rs.getString("NAME"));
				u.setEmail(rs.getString("EMAIL"));
				u.setPassword(rs.getString("PASSWORD"));
				u.setRole(rs.getString("ROLE"));
				u.setCreatedAt(rs.getString("CREATED_AT"));
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return u;
	}

	// 5. Search member by email
	@Override
	public User searchByEmail(String email) {

		String query = "SELECT * FROM USERS WHERE EMAIL = ? AND ROLE = 'MEMBER'";

		User u = null;

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, email);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				u = new User();

				u.setUserId(rs.getInt("USER_ID"));
				u.setName(rs.getString("NAME"));
				u.setEmail(rs.getString("EMAIL"));
				u.setPassword(rs.getString("PASSWORD"));
				u.setRole(rs.getString("ROLE"));
				u.setCreatedAt(rs.getString("CREATED_AT"));
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return u;
	}

	// 6. Update member
	@Override
	public boolean updateMember(User u) {

	    String query = "UPDATE USERS SET NAME = ?, EMAIL = ? WHERE USER_ID = ? AND ROLE = 'MEMBER'";

	    int res = 0;

	    try {
	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, u.getName());
	        ps.setString(2, u.getEmail());
	        ps.setInt(3, u.getUserId());

	        res = ps.executeUpdate();
	        ps.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return res > 0;
	}
	
	// 7. Delete member
	@Override
	public boolean deleteMember(String email) {

		String query = "DELETE FROM USERS WHERE EMAIL = ? AND ROLE = 'MEMBER'";

		int res = 0;

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, email);

			res = ps.executeUpdate();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return res > 0;
	}
	
	//8.Update Password(forgot password)
	@Override
	public boolean updatePassword(String email, String password, String role) {

	    String query = "UPDATE USERS SET PASSWORD = ? WHERE EMAIL = ? AND ROLE = ?";

	    int res = 0;

	    try {

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, password);
	        ps.setString(2, email);
	        ps.setString(3, role);

	        res = ps.executeUpdate();

	        ps.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return res > 0;

	}
	
	
	//9.search by email and role for updation of password
	@Override
	public User searchByEmailAndRole(String email, String role) {

	    String query = "SELECT * FROM USERS WHERE EMAIL = ? AND ROLE = ?";

	    User u = null;

	    try {

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, email);
	        ps.setString(2, role);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            u = new User();

	            u.setUserId(rs.getInt("USER_ID"));
	            u.setName(rs.getString("NAME"));
	            u.setEmail(rs.getString("EMAIL"));
	            u.setPassword(rs.getString("PASSWORD"));
	            u.setRole(rs.getString("ROLE"));
	        }

	        rs.close();
	        ps.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return u;
	}
}

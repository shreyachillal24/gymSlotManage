package com.gym.dao;

import java.util.List;
import com.gym.model.User;

public interface UserDao {
	public boolean signup(User u);

	public User login(String email, String password, String role);

	public List<User> viewAllMembers();

	public User searchById(int id);

	public User searchByEmail(String email);

	public boolean updateMember(User u);

	public boolean deleteMember(String email);
	
	public boolean updatePassword(String email, String password, String role);
	
	public User searchByEmailAndRole(String email, String role); //for update password
}

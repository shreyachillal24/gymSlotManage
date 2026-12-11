package com.gym.main;
import java.util.Scanner;

import com.gym.dao.UserDao;
import com.gym.dao.UserDaoImp;
import com.gym.model.User;
import com.gym.operations.MemberSignUp;
import com.gym.operations.MemberLogin;
import com.gym.operations.AdminSignUp;
import com.gym.operations.AdminLogin;
import com.gym.operations.ViewMembers;
import com.gym.operations.SearchMember;
import com.gym.operations.UpdateMember;
import com.gym.operations.DeleteMember;
public class Main {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        UserDao dao = new UserDaoImp();

	        MemberSignUp memberSignUp = new MemberSignUp();
	        MemberLogin memberLogin = new MemberLogin();

	        AdminSignUp adminSignUp = new AdminSignUp();
	        AdminLogin adminLogin = new AdminLogin();

	        ViewMembers viewMembers = new ViewMembers();
	        SearchMember searchMember = new SearchMember();
	        UpdateMember updateMember = new UpdateMember();
	        DeleteMember deleteMember = new DeleteMember();

	        while (true) {

	            System.out.println("\n===== GYM SLOT MANAGEMENT SYSTEM =====");
	            System.out.println("1. Member Signup");
	            System.out.println("2. Member Login");
	            System.out.println("3. Admin Signup");
	            System.out.println("4. Admin Login");
	            System.out.println("5. Exit");

	            System.out.print("Enter your choice: ");
	            int choice = Integer.parseInt(sc.nextLine());

	            switch (choice) {

	                case 1:
	                    memberSignUp.signUp(sc, dao);
	                    break;

	                case 2:

	                    User member = memberLogin.login(sc, dao);

	                    if (member != null) {

	                        boolean memberLoggedIn = true;

	                        while (memberLoggedIn) {

	                            System.out.println("\n--- Member Menu ---");
	                            System.out.println("1. View My Profile");
	                            System.out.println("2. Logout");

	                            System.out.print("Enter your choice: ");
	                            int memberChoice = Integer.parseInt(sc.nextLine());

	                            switch (memberChoice) {

	                                case 1:
	                                    System.out.println("\n--- My Profile ---");
	                                    System.out.println(member);
	                                    break;

	                                case 2:
	                                    System.out.println("Member logged out!");
	                                    memberLoggedIn = false;
	                                    break;

	                                default:
	                                    System.out.println("Invalid choice!");
	                            }
	                        }
	                    }

	                    break;

	                case 3:
	                    adminSignUp.signUp(sc, dao);
	                    break;

	                case 4:

	                    User admin = adminLogin.login(sc, dao);

	                    if (admin != null) {

	                        boolean adminLoggedIn = true;

	                        while (adminLoggedIn) {

	                            System.out.println("\n--- Admin Menu ---");
	                            System.out.println("1. View All Members");
	                            System.out.println("2. Search Member");
	                            System.out.println("3. Update Member");
	                            System.out.println("4. Delete Member");
	                            System.out.println("5. Logout");

	                            System.out.print("Enter your choice: ");
	                            int adminChoice = Integer.parseInt(sc.nextLine());

	                            switch (adminChoice) {

	                                case 1:
	                                    viewMembers.viewMembers(dao);
	                                    break;

	                                case 2:
	                                    searchMember.searchMember(sc, dao);
	                                    break;

	                                case 3:
	                                    updateMember.updateMember(sc, dao);
	                                    break;

	                                case 4:
	                                    deleteMember.deleteMember(sc, dao);
	                                    break;

	                                case 5:
	                                    System.out.println("Admin logged out!");
	                                    adminLoggedIn = false;
	                                    break;

	                                default:
	                                    System.out.println("Invalid choice!");
	                            }
	                        }
	                    }

	                    break;

	                case 5:
	                    System.out.println("Thank you for using Gym Slot Management System!");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }
	}

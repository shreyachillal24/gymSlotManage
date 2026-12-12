
package com.gym.main;

import java.util.Scanner;

import com.gym.dao.UserDao;
import com.gym.dao.UserDaoImp;
import com.gym.dao.BookingDao;
import com.gym.dao.BookingDaoImp;

import com.gym.model.User;

import com.gym.operations.MemberSignUp;
import com.gym.operations.MemberLogin;
import com.gym.operations.AdminSignUp;
import com.gym.operations.AdminLogin;

import com.gym.operations.ViewMembers;
import com.gym.operations.SearchMember;
import com.gym.operations.UpdateMember;
import com.gym.operations.DeleteMember;

import com.gym.operations.BookSlot;
import com.gym.operations.ViewAvailableSeats;
import com.gym.operations.ViewMyBookings;
import com.gym.operations.CancelBooking;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDao dao = new UserDaoImp();
        BookingDao bookingDao = new BookingDaoImp();

        MemberSignUp memberSignUp = new MemberSignUp();
        MemberLogin memberLogin = new MemberLogin();

        AdminSignUp adminSignUp = new AdminSignUp();
        AdminLogin adminLogin = new AdminLogin();

        ViewMembers viewMembers = new ViewMembers();
        SearchMember searchMember = new SearchMember();
        UpdateMember updateMember = new UpdateMember();
        DeleteMember deleteMember = new DeleteMember();

        BookSlot bookSlot = new BookSlot();
        ViewAvailableSeats viewSeats = new ViewAvailableSeats();
        ViewMyBookings viewBookings = new ViewMyBookings();
        CancelBooking cancelBooking = new CancelBooking();

        while (true) {

            System.out.println("\n===== GYM SLOT MANAGEMENT SYSTEM =====");
            System.out.println("1. Member Signup");
            System.out.println("2. Member Login");
            System.out.println("3. Admin Signup");
            System.out.println("4. Admin Login");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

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
                            System.out.println("2. View Available Seats");
                            System.out.println("3. Book Gym Slot");
                            System.out.println("4. View My Bookings");
                            System.out.println("5. Cancel Booking");
                            System.out.println("6. Logout");

                            System.out.print("Enter your choice: ");
                            int memberChoice = sc.nextInt();
                            sc.nextLine();

                            switch (memberChoice) {

                                case 1:
                                    System.out.println("\n--- My Profile ---");
                                    System.out.println(member);
                                    break;

                                case 2:
                                    viewSeats.viewSeats(sc, bookingDao);
                                    break;

                                case 3:
                                    bookSlot.bookSlot(sc, bookingDao, member);
                                    break;

                                case 4:
                                    viewBookings.viewBookings(bookingDao, member);
                                    break;

                                case 5:
                                    cancelBooking.cancelBooking(sc, bookingDao, member);
                                    break;

                                case 6:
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
                            int adminChoice = sc.nextInt();
                            sc.nextLine();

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

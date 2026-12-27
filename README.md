# Gym Slot Management System

A web-based Gym Slot Management System developed using **Core Java, JDBC, MySQL, Java Servlets, JSP, HTML, CSS and JavaScript**.

The application allows gym members to register, log in, view available gym seats, book workout slots, manage bookings and maintain their profiles. Administrators can manage member accounts through a dedicated admin dashboard.

---

## 1. Project Overview

Managing gym seating and workout schedules manually can lead to booking conflicts, poor seat utilization and difficulty tracking reservations.

The Gym Slot Management System provides a centralized platform where members can reserve available gym seats for specific durations. Administrators can manage registered members and monitor membership information.

The application follows a simple layered structure using Java DAO classes, Servlets and JSP pages.

## 2. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| JDBC | Database connectivity |
| MySQL 8.0 | Database management |
| Java Servlets | Request handling and application logic |
| JSP | Dynamic web pages |
| HTML5 | Page structure |
| CSS3 | Styling and responsive layouts |
| JavaScript | Frontend interactions |
| Apache Tomcat 10.1 | Web application server |
| Eclipse IDE | Development environment |
| Git and GitHub | Version control and collaboration |

## 3. Main Features

### Member Module

- Member registration and login.
- Member logout.
- View personal profile.
- View available gyms and seats.
- Book a gym seat for a selected duration.
- View personal booking history.
- Cancel active bookings.
- Forgot password and password reset.

### Admin Module

- Admin login and logout.
- Restricted admin registration.
- View all registered members.
- Search members by ID or email.
- Update member information.
- Delete member accounts.
- Forgot password and password reset.

### Gym Slot Booking

- Supports multiple gyms and seats.
- Members can select a gym, seat and booking duration.
- Prevents overlapping reservations.
- Prevents multiple members from booking the same seat during overlapping periods.
- Automatically identifies completed bookings based on their end time.

## 4. Project Architecture

The application follows a simple DAO-based architecture.

```text
                 USER
                   |
                   v
             JSP FRONTEND
                   |
                   v
              SERVLETS
                   |
                   v
               DAO LAYER
                   |
                   v
             JDBC CONNECTION
                   |
                   v
                MYSQL
```

### Package Structure

```text
src/
|
+-- com.gym.database/
|      +-- Connect.java
|
+-- com.gym.model/
|      +-- User.java
|      +-- Booking.java
|      +-- Gym.java
|      +-- GymSeat.java
|
+-- com.gym.dao/
|      +-- UserDao.java
|      +-- UserDaoImp.java
|      +-- BookingDao.java
|      +-- BookingDaoImp.java
|
+-- com.gym.operations/
|      +-- MemberSignUp.java
|      +-- MemberLogin.java
|      +-- AdminSignUp.java
|      +-- AdminLogin.java
|      +-- BookSlot.java
|      +-- CancelBooking.java
|      +-- ViewMembers.java
|      +-- SearchMember.java
|      +-- UpdateMember.java
|      +-- DeleteMember.java
|      +-- ViewAvailableSeats.java
|      +-- ViewMyBookings.java
|
+-- com.gym.servlet/
|      +-- MemberWebLoginServlet.java
|      +-- MemberWebSignupServlet.java
|      +-- MemberDashboardServlet.java
|      +-- MemberProfileServlet.java
|      +-- AvailableSeatsServlet.java
|      +-- BookSlotServlet.java
|      +-- ViewMyBookingsServlet.java
|      +-- CancelBookingServlet.java
|      +-- MemberLogoutServlet.java
|      +-- AdminWebLoginServlet.java
|      +-- AdminWebSignupServlet.java
|      +-- AdminDashboardServlet.java
|      +-- AdminLogoutServlet.java
|      +-- ViewMembersServlet.java
|      +-- SearchMemberServlet.java
|      +-- UpdateMemberServlet.java
|      +-- DeleteMemberServlet.java
|      +-- ForgotPasswordServlet.java
|      +-- ResetPasswordServlet.java
|
+-- main/
       +-- webapp/
             +-- index.jsp
             +-- admin/
             +-- member/
             +-- css/
             +-- js/
             +-- images/
             +-- WEB-INF/
```

## 5. Database Design

Database name: `gym_slot_management`

The application uses the following main tables:

| Table | Description |
|---|---|
| USERS | Stores member and administrator information |
| GYMS | Stores gym details |
| GYM_SEATS | Stores seats available in each gym |
| BOOKINGS | Stores member booking and reservation information |

### Important Database Fields

**USERS**
- USER_ID
- NAME
- EMAIL
- PASSWORD
- ROLE
- CREATED_AT

**GYMS**
- GYM_ID
- GYM_NAME

**GYM_SEATS**
- SEAT_ID
- GYM_ID
- SEAT_NAME

**BOOKINGS**
- BOOKING_ID
- USER_ID
- SEAT_ID
- START_TIME
- END_TIME
- STATUS

## 6. Booking Process

1. The member logs into the application.
2. The member selects a gym.
3. Available seats are displayed.
4. The member selects a seat and booking duration.
5. The system checks seat availability.
6. The booking is saved in the database.
7. The member can view or cancel their booking.
8. Once the booking duration ends, the seat becomes available for another reservation.

The booking implementation uses database transactions and row locking to help prevent conflicting reservations.

## 7. Installation and Setup

### Prerequisites

Install the following:

- JDK 21
- Eclipse IDE
- MySQL Server 8.0
- Apache Tomcat 10.1
- MySQL Connector/J

### Step 1: Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### Step 2: Import into Eclipse

1. Open Eclipse.
2. Select File → Import.
3. Choose Existing Projects into Workspace.
4. Select the cloned project directory.
5. Finish the import.

### Step 3: Configure MySQL

1. Start MySQL Server.
2. Create the database named `gym_slot_management`.
3. Execute the project's database schema script.
4. Ensure the required tables are created.

### Step 4: Configure Database Connectivity

The database connection uses an environment variable for the password.

The connection configuration is maintained in:

```text
src/com/gym/database/Connect.java
```

Set the environment variable:

**Windows Command Prompt:**

```cmd
setx DB_PASSWORD "your_mysql_password"
```

Restart Eclipse after setting the environment variable.

### Step 5: Configure Tomcat

1. Add Apache Tomcat 10.1 to Eclipse.
2. Configure the project to use the Tomcat server.
3. Ensure the MySQL Connector/J library is available in the project build path.
4. Run the project on the server.

### Step 6: Open the Application

```text
http://localhost:8080/GymSlotManagement/
```

## 8. User Interface

The application provides separate interfaces for members and administrators.

**Member Dashboard**
- My Profile
- Available Seats
- Book Gym Slot
- My Bookings
- Cancel Booking
- Logout

**Admin Dashboard**
- View All Members
- Search Member
- Update Member
- Delete Member
- Register New Admin
- Logout

## 9. Security and Validation

- Separate login functionality for members and administrators.
- Role-based access checks for protected dashboards and operations.
- Session-based authentication.
- Server-side validation of booking inputs.
- Admin registration restricted to authenticated administrators.
- Database passwords configured through environment variables.

**Note:** The current password storage and email-only password reset implementation are simplified for academic demonstration purposes. They should be upgraded with secure password hashing and verified reset tokens or OTP before production deployment.

## 10. Advantages

- Simplifies gym seat reservation.
- Reduces booking conflicts.
- Provides centralized member management.
- Makes booking information easy to access.
- Separates member and administrator operations.
- Reduces manual reservation management.

## 11. Future Enhancements

- OTP-based password recovery.
- Secure password hashing.
- Online payment integration.
- Email and SMS booking notifications.
- Advanced booking analytics.
- Mobile application support.
- Real-time seat availability updates.

## 12. Conclusion

The Gym Slot Management System provides a centralized solution for gym seat reservation and member management.

By combining Core Java, JDBC, MySQL, Servlets and JSP, the project demonstrates backend development, database operations, session management, role-based access control and reservation handling in a web-based application.

---

**Project:** Gym Slot Management System  
**Technology:** Java, JDBC, MySQL, Servlets, JSP, HTML, CSS and JavaScript  
**Server:** Apache Tomcat 10.1  
**IDE:** Eclipse

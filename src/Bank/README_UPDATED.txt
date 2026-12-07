BANK MANAGEMENT SYSTEM - REVIEW / SETUP NOTES

Project type
- Java Swing desktop application
- MySQL database: bankmanagementsystem
- Required external libraries: MySQL Connector/J and JCalendar (com.toedter.calendar.JDateChooser)

Changes made in this updated copy
- Replaced string-concatenated SQL in Deposite6.java with a PreparedStatement.
- Added a database-connection null check and closes the deposit connection after use.
- Preserved the existing UI and database table/column names for compatibility.

Issues to address before using this as a real banking application
1. Database credentials are hard-coded in conn.java, AdminDashboard.java and CustomerPage.java. Move credentials to environment/configuration outside source control; rotate the password already embedded in this project.
2. AdminLogin.java appears to compare the supplied admin password directly with the database `password` column. Store salted password hashes and verify them with a password-hashing library (Argon2id/bcrypt/PBKDF2); do not store plaintext passwords.
3. Customer PINs are passed around as strings and used in database queries. For a real system, never store PINs in plaintext, never display PINs (even partially), and use a secure authentication/session design.
4. The deposit/withdrawal flows should be reviewed together for transaction consistency, duplicate submissions, insufficient-balance handling, and concurrent transactions. This is a student/demo project, not production banking software.
5. Add database constraints and indexes, input validation, audit logging, role checks for every admin action, and automated tests.
6. Avoid showing stack traces or raw database errors to users. Log technical details privately and show safe messages in the UI.
7. Configure assets as classpath resources (`icon/atm.jpg`, `icon/logo.jpg`) in the build output; check resource paths when running from an IDE or packaged JAR.

Database setup
- Create/import the schema expected by the Java files, including tables: signup, signuptwo, signupthree, login, bank, and admin.
- Ensure the bank table has columns named pin, date, type, amount, because the deposit code now explicitly names these columns.
- Configure MySQL Connector/J and JCalendar on the project's classpath.
- Update connection settings before running. The current source still contains the project's original credentials for compatibility, so do not publish this ZIP or deploy it with those credentials.

Build note
- A compile check with only the JDK reports missing `com.toedter.calendar.JDateChooser`; add the JCalendar dependency before compiling. No database-backed runtime test was possible without the required database and schema.

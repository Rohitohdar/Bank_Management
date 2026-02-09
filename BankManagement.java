import java.sql.*;
import java.util.Scanner;

public class BankManagement {

    static final String URL = "jdbc:mysql://localhost:3306/Bank";
    static final String USER = "root";
    static final String PASS = "Dbms@2005";

    public static void main(String[] args) {

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASS);
                Scanner sc = new Scanner(System.in)
        ) {

            Class.forName("com.mysql.cj.jdbc.Driver");

            while (true) {

                System.out.println("\n--- BANK MANAGEMENT ---");
                System.out.println("1. Customer Registration");
                System.out.println("2. Add Account Details");
                System.out.println("3. Deposit");
                System.out.println("4. Withdraw");
                System.out.println("5. Display Details");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    // 1. Register Customer
                    case 1:

                        System.out.print("Account No: ");
                        int accNo = sc.nextInt();

                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();

                        System.out.print("Aadhar: ");
                        int aadhar = sc.nextInt();

                        System.out.print("PAN: ");
                        int pan = sc.nextInt();

                        String sql1 =
                                "INSERT INTO BCustomer VALUES(?,?,?,?,?)";

                        PreparedStatement ps1 =
                                con.prepareStatement(sql1);

                        ps1.setInt(1, accNo);
                        ps1.setString(2, name);
                        ps1.setInt(3, age);
                        ps1.setInt(4, aadhar);
                        ps1.setInt(5, pan);

                        ps1.executeUpdate();

                        System.out.println("Customer Registered!");

                        break;


                    // 2. Add Account Details
                    case 2:

                        System.out.print("Account No: ");
                        int uid = sc.nextInt();

                        System.out.print("Opening Balance: ");
                        int bal = sc.nextInt();

                        System.out.print("IFSC: ");
                        int ifsc = sc.nextInt();

                        sc.nextLine();
                        System.out.print("Branch: ");
                        String branch = sc.nextLine();

                        String sql2 =
                                "INSERT INTO AccDetail VALUES(?,?,?,?)";

                        PreparedStatement ps2 =
                                con.prepareStatement(sql2);

                        ps2.setInt(1, uid);
                        ps2.setInt(2, bal);
                        ps2.setInt(3, ifsc);
                        ps2.setString(4, branch);

                        ps2.executeUpdate();

                        System.out.println("Account Created!");

                        break;


                    // 3. Deposit
                    case 3:

                        System.out.print("Account No: ");
                        int dAcc = sc.nextInt();

                        System.out.print("Amount: ");
                        int damt = sc.nextInt();

                        if (damt <= 0) {
                            System.out.println("Invalid Amount!");
                            break;
                        }

                        String sql3 =
                                "UPDATE AccDetail SET balance = balance + ? WHERE U_Id=?";

                        PreparedStatement ps3 =
                                con.prepareStatement(sql3);

                        ps3.setInt(1, damt);
                        ps3.setInt(2, dAcc);

                        ps3.executeUpdate();

                        System.out.println("Deposit Successful!");

                        break;


                    // 4. Withdraw
                    case 4:

                        System.out.print("Account No: ");
                        int wAcc = sc.nextInt();

                        System.out.print("Amount: ");
                        int wamt = sc.nextInt();

                        if (wamt <= 0 || wamt % 100 != 0) {
                            System.out.println("Invalid Amount!");
                            break;
                        }

                        String sql4 =
                                "UPDATE AccDetail SET balance = balance - ? WHERE U_Id=? AND balance>=?";

                        PreparedStatement ps4 =
                                con.prepareStatement(sql4);

                        ps4.setInt(1, wamt);
                        ps4.setInt(2, wAcc);
                        ps4.setInt(3, wamt);

                        int rows = ps4.executeUpdate();

                        if (rows > 0)
                            System.out.println("Withdraw Successful!");
                        else
                            System.out.println("Insufficient Balance!");

                        break;


                    // 5. Display
                    case 5:

                        String sql5 =
                                "SELECT c.Acc_no, c.C_Name, c.C_age, c.Aadhar, c.Pan_No," +
                                        " a.balance, a.IFSCode, a.branch " +
                                        "FROM BCustomer c " +
                                        "INNER JOIN AccDetail a " +
                                        "ON c.Acc_no = a.U_Id";

                        PreparedStatement ps5 =
                                con.prepareStatement(sql5);

                        ResultSet rs =
                                ps5.executeQuery();

                        System.out.println("\nAccNo Name Age Aadhar PAN Balance IFSC Branch");

                        while (rs.next()) {

                            System.out.println(
                                    rs.getInt(1) + " " +
                                            rs.getString(2) + " " +
                                            rs.getInt(3) + " " +
                                            rs.getInt(4) + " " +
                                            rs.getInt(5) + " " +
                                            rs.getInt(6) + " " +
                                            rs.getInt(7) + " " +
                                            rs.getString(8)
                            );
                        }

                        break;


                    // 6. Exit
                    case 6:
                        System.out.println("Thank You!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

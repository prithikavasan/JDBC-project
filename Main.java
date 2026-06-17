import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{

        //Class.forName("com.mysql.cj.jdbc.Driver"); //optional

        String url="jdbc:mysql://localhost:3306/company";
        String user="root";
        String password="prithika@4103";
        Connection con = DriverManager.getConnection(url, user, password);

        
        Scanner in = new Scanner(System.in);
        
        boolean flag = true;
        int id;
        System.out.println("------Employee Management System------");
        while(flag){
        System.out.println("1. Add Employee ");
        System.out.println("2. View All Employee ");
        System.out.println("3. Search by ID ");
        System.out.println("4. Update Employee ");
        System.out.println("5. Delete Employee ");
        System.out.println("6. Exit...........");
        System.out.println();
        System.out.println("Enter you choice.....");
        int choice = in.nextInt();

            switch(choice){
                case 1:
                    System.out.println("Enter the ID of the Employee: ");
                    id=in.nextInt();
                    in.nextLine();
                    System.out.println("Enter the name of the Employee: ");
                    String name=in.nextLine();
                    System.out.println("Enter the Role of the Employee: ");
                    String role=in.nextLine();
                    System.out.println("Enter the Salary of the Employee: ");
                    Double salary = in.nextDouble();

                    String sql1 = "INSERT INTO employees(id, name, role, salary) values (?,?,?,?)";
                    try (PreparedStatement ps1 = con.prepareStatement(sql1)){
                    ps1.setInt(1, id);
                    ps1.setString(2, name);
                    ps1.setString(3, role);
                    ps1.setDouble(4, salary);
                    ps1.executeUpdate();
                    }
                    break;

                case 2:
                    System.out.println("All Employee Details: ");
                    String sql2 = "SELECT * FROM employees";
                    try (PreparedStatement ps2 = con.prepareStatement(sql2);
                    ResultSet rs = ps2.executeQuery()){
                    while(rs.next()){
                        System.out.println(rs.getInt("id")+"  "+rs.getString("name")+"  "+rs.getString("role")+"  "+rs.getDouble("salary"));
                    }
                }
                    break;
                
                case 3:
                    System.out.println("Enter the ID to view Employee: ");
                    id=in.nextInt();
                    String sql3 = "SELECT * FROM employees WHERE id=?";
                    try(PreparedStatement ps3=con.prepareStatement(sql3)){
                    ps3.setInt(1,id);
                    try (ResultSet rs1=ps3.executeQuery()){
                    while(rs1.next()){
                         System.out.println(rs1.getInt("id")+"  "+rs1.getString("name")+"  "+rs1.getString("role")+"  "+rs1.getDouble("salary"));
                    }
                }
            }
                    break;
                
                case 4:
                    System.out.println("Enter the ID to Update Employee: ");
                    id=in.nextInt();
                    in.nextLine();
                    System.out.println("Enter the field to update: ");
                    String field=in.nextLine();
                    if(field.equalsIgnoreCase("id")){
                        System.out.println("Enter the new Id: ");
                        int newId=in.nextInt();
                        String sql4 = "UPDATE employees SET id=? WHERE id=?";
                       try (PreparedStatement ps4=con.prepareStatement(sql4)){
                        ps4.setInt(1,newId);
                        ps4.setInt(2, id);
                        ps4.executeUpdate();
                       }

                    }
                    else if(field.equalsIgnoreCase("name")){
                        System.out.println("Enter the new name: ");
                        String newName=in.nextLine();
                        String sql4 = "UPDATE employees SET name=? WHERE id=?";
                        try (PreparedStatement ps4=con.prepareStatement(sql4)){
                        ps4.setString(1,newName);
                        ps4.setInt(2, id);
                        ps4.executeUpdate();
                        }
                    }
                    else if(field.equalsIgnoreCase("role")){
                        System.out.println("Enter the new role: ");
                        String newRole=in.nextLine();
                        String sql4 = "UPDATE employees SET role=? WHERE id=?";
                        try (PreparedStatement ps4=con.prepareStatement(sql4)){

                        ps4.setString(1,newRole);
                        ps4.setInt(2, id);
                        ps4.executeUpdate();
                        }
                    }
                    else if(field.equalsIgnoreCase("salary")){
                        System.out.println("Enter the new salary: ");
                        Double newSalary=in.nextDouble();
                        String sql4 = "UPDATE employees SET salary=? WHERE id=?";
                        try (PreparedStatement ps4=con.prepareStatement(sql4)){
                        ps4.setDouble(1,newSalary);
                        ps4.setInt(2, id);
                        ps4.executeUpdate();
                    }
                }
                    System.out.println("Employee Updated Successfully.................");
                    break;
                case 5:
                    System.out.println("Enter the Id to delete Employee: ");
                    id=in.nextInt();
                    String sql5="DELETE FROM employees WHERE id=?";
                    try (PreparedStatement ps5=con.prepareStatement(sql5)){
                    ps5.setInt(1,id);
                    ps5.executeUpdate();
                    }
                    break;
                
                case 6:
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        in.close();
        con.close();
    }
}

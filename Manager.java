import java.util.*;
public class Manager{
    ArrayList<Employee> list = new ArrayList<>();
    public void addEmployee(int id, String name, String role, Double salary){
        list.add(new Employee(id, name, role, salary));
        System.out.println("Employee added Successfully----------");
    }
    public void viewEmployee(){
        for(Employee e: list){
            System.out.println("Employee ID: "+ e.id);
            System.out.println("Employee Name: "+e.name);
            System.out.println("Employee Role: "+e.role);
            System.out.println("Employee Salary: "+e.salary);
            System.out.println();
            System.out.println("----------------------------------------------------");
            System.out.println();
        }
    }
    public void searchById(int id){
        for(Employee e:list){
            if(e.id==id){
                System.out.println("Employee ID: "+ e.id);
                System.out.println("Employee Name: "+e.name);
                System.out.println("Employee Role: "+e.role);
                System.out.println("Employee Salary: "+e.salary);
            }
        }
    }
    public void updateEmployee(int id, int newId){
        for(Employee e: list){
            if(e.id==id){
                e.id=newId;
            }
        }
    }

    public void updateEmployee(int id, String newName){
        for(Employee e: list){
            if(e.id==id){
                e.name=newName;
            }
        }
    }
    public void updateEmployee(String role, int id){
        for(Employee e: list){
            if(e.id==id){
                e.role=role;
            }
        }
    }
    public void updateEmployee(int id, Double salary){
        for(Employee e: list){
            if(e.id==id){
                e.salary=salary;
            }
        }
    }
    public void deleteEmployee(int id){
        for(Employee e:list){
            if(e.id==id){
                list.remove(e);
                System.out.println("Employee deleted Successfully...........");
                return;
            }
        }
    }
    
}
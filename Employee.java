public class Employee {
    int ID;
    String name;
    int salary;

    Employee(int ID, String name, int salary){
        this.ID = ID;
        this.name = name;
        this.salary = salary;
    }

    Employee(Employee e1){
        this.ID = e1.ID;
        this.name = e1.name;
        this.salary = e1.salary;
    }



    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("ID: " + ID);
        System.out.println("-------------");
    }

    public static void main(String[] args){
        Employee e1 = new Employee(1001, "Hamza", 10);
        Employee e2 = new Employee(e1);
        e2.salary = 50;

        e1.displayInfo();
        e2.displayInfo();
    }

}

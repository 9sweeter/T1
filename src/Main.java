// Entry point: the program starts running here
public class Main {
    public static void main(String[] args) {
        // Create an employee using the constructor (count goes up by 1)
        Employee employeeNadia = new Employee("Nadia", 29, "Finance");
        System.out.println(employeeNadia.getName());        // print name using the getter
        System.out.println(employeeNadia.getAge());         // print age using the getter
        System.out.println(employeeNadia.getDepartment());  // print department using the getter
        employeeNadia.work();                                // print the work sentence
        System.out.println("Count: " + Employee.getCount()); // static call: prints shared count

        // Second employee; setters change age and department after creation
        Employee employeeOmar = new Employee("Omar Bin Akbar", 35, "Advertisement");
        employeeOmar.setAge(36);                // change age with the setter
        employeeOmar.setDepartment("Marketing"); // change department with the setter
        System.out.println(employeeOmar.getName());
        System.out.println(employeeOmar.getAge());
        System.out.println(employeeOmar.getDepartment());
        employeeOmar.work();
        System.out.println("Count: " + Employee.getCount());

        // Third employee; setName changes the name after creation
        Employee employeeMary = new Employee("Mary", 29, "HR");
        employeeMary.setName("Maria Braun");
        System.out.println(employeeMary.getName());
        System.out.println(employeeMary.getAge());
        System.out.println(employeeMary.getDepartment());
        employeeMary.work();
        System.out.println("Count: " + Employee.getCount());

        // Static method called without creating an object
        Employee.toTestStaticWithoutObject();
    }
}
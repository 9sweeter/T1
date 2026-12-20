// Employee class: stores info about one employee and lets us read/change it
public class Employee {
    // Each employee's own data, hidden from outside code (private)
    private String name;
    private int age;
    private String department;

    // Shared by ALL employees (static), counts how many Employee objects were created
    private static int count = 0;

    // Constructor: runs when "new Employee(...)" is called, sets the data and counts the employee
    public Employee(String name, int age, String department) {
        this.name = name;             // save the name passed in
        this.age = age;               // save the age passed in
        this.department = department; // save the department passed in
        count++;                      // add 1 to the shared count
    }

    // Prints a sentence about this employee's work
    public void work() {
        System.out.println(name + " is working in " + department + ".");
    }

    // Static method: belongs to the class, so it's called as Employee.toTestStaticWithoutObject()
    public static void toTestStaticWithoutObject() {
        System.out.println("tested");
    }

    // Getter for name: returns the current name
    public String getName() {
        return name;
    }

    // Setter for name: changes the name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age: returns the current age
    public int getAge() {
        return age;
    }

    // Setter for age: changes the age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter for department: returns the current department
    public String getDepartment() {
        return department;
    }

    // Setter for department: changes the department
    public void setDepartment(String department) {
        this.department = department;
    }

    // Static getter: returns the shared count (called as Employee.getCount())
    public static int getCount() {
        return count;
    }

    // Static setter: changes the shared count
    public static void setCount(int count) {
        Employee.count = count; // Employee.count refers to the class's count, not a parameter
    }
}
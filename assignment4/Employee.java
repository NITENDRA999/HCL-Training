package HclTranning.assignment4;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Employee {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static void main(String[] args) {


        List<Employee> employeeList = new ArrayList<>(Arrays.asList(
                new Employee(1, "Aman", 20000),
                new Employee(2, "Ram", 45000),
                new Employee(3, "Nikhil", 50000),
                new Employee(4, "Naman", 32000),
                new Employee(5, "Karan", 46000)
        ));


        Predicate<Employee> isMoreThen40k = (e) -> e.salary > 40000;
        List<Employee> higherSalary = employeeList.stream()
                .filter(isMoreThen40k)
                .toList();

        Function<Employee, String> convertToUpperCase = e -> e.name.toUpperCase();
        List<String> upperCaseName = employeeList.stream()
                .map(convertToUpperCase)
                .toList();

        Consumer<Employee> employeeConsumer = (e) -> {
            System.out.println("Employee id: " + e.id);
            System.out.println("Name: " + e.name);
            System.out.println("Salary: " + e.salary);
        };
        Supplier<String> supplier = () -> employeeList.get(new Random().nextInt(employeeList.size())).name;


        System.out.println("enter one option ex 1");
        System.out.println("1: get employee with higher salary");
        System.out.println("2: get uppercase user name");
        System.out.println("3: display employee detail");
        System.out.println("4: get a random use name");
        System.out.println("5: display all user name");
        System.out.println("click -1 to exit the system");
        Scanner sc = new Scanner(System.in);
        while (true) {
            int n = sc.nextInt();
            if (n == -1) {
                break;
            } else {
                switch (n) {
                    case 1:
                        System.out.println("Employees with higher salary");
                        for (Employee e : higherSalary) {
                            System.out.print("name: " + e.name);
                            System.out.println("salary: " + e.salary);
                        }
                        break;
                    case 2:
                        System.out.println("Employees names with upper case letter");
                        upperCaseName.forEach(System.out::println);
                        break;
                    case 3:
                        System.out.println("All user details");
                        employeeList.stream().forEach(employeeConsumer);
                        break;
                    case 4:
                        System.out.println("Random user name");
                        System.out.println(supplier.get());
                        break;
                    case 5:
                        System.out.println("All user names");
                        upperCaseName.forEach(System.out::println);
                        break;
                    default:
                        System.out.println("wrong option");
                        break;
                }
            }
        }
        System.out.println("Thank you for using..... \nvisit again....");
    }
}

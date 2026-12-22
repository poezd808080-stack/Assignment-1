import java.util.Scanner;public class Main {
    public static void main(String[] args) {
        System.out.println("employeee management system");
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter the number of employees:");
        int n = scanner.nextInt();

        for(int i = 0; i < n; i++) {
            System.out.println("Employee " + (i + 1));
        }
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setFirstname("Emma");
        employee.setLastname("Wilson");
        employee.setSalary(350000.0);

        System.out.println(employee.getId());
        System.out.println(employee.getFirstname());
        System.out.println(employee.getLastname());
        System.out.println(employee.getSalary());
    }
}
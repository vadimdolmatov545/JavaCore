package lesson5.homework;

import java.util.Random;

public class TestEmployee {

    private static final int EMPLOYEE_COUNT = 5;
    private static final int MIN_AGE = 40;
    private static final Random random = new Random();



    public static void main(String[] args) {

    Employee [] employees = new Employee[EMPLOYEE_COUNT];
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            employees [i] = createEmployee(i);
        }

        for (Employee employee : employees){
            if (employee.getAge() > MIN_AGE)
                employee.info();
        }


    }

//    private static Employee createEmployee(int i) {
//        Employee employee = new Employee("worker " + i,
//                "surname " + i," lastname " + i,
//                "mailer " + i," workermail" + i,799966623,
//                30000,random.nextInt(30) + 40);
//        return employee;
//    }


    private static Employee createEmployee(int i) {
        return new Employee("worker " + i,
                "surname " + i," lastname " + i,
                "mailer " + i," workermail" + i,799966623,
                30000,random.nextInt(30) + 40);

    }
}

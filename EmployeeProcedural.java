public class EmployeeProcedural {
    public static void main(String[] args) {
        double[] salaries = {25000.0, 55000.5, 47000.0, 62000.75};
        double max = salaries[0];

        for (int i = 1; i < salaries.length; i++) {
            if (salaries[i] > max) {
                max = salaries[i];
            }
        }

        System.out.printf("Highest salary in the department: %.2f\n", max);
    }
}

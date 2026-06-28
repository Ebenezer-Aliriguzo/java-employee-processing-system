package employee.processor;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamProcessingMain {

    public static void main(String[] args) {
        // Operational Requirement 1: Initialize and store the corporate employee dataset
        List<Employee> staffRegistry = new ArrayList<>();
        staffRegistry.add(new Employee("Aliriguzo Uzoma", 34, "Information Technology", 85000.00));
        staffRegistry.add(new Employee("Ebenezer Johnson", 28, "Human Resources", 54000.00));
        staffRegistry.add(new Employee("Chidi Egwu", 42, "Financial Engineering", 98000.00));
        staffRegistry.add(new Employee("Sarah Collins", 31, "Marketing Administration", 62000.00));
        staffRegistry.add(new Employee("David Vance", 25, "Operations Management", 48000.00));

        System.out.println("=== Employee Stream Data Processing System ===");
        System.out.println("Total initial records loaded: " + staffRegistry.size());

        // Operational Requirement 2: Implement the Function interface contract
        // This takes an Employee object and transforms it into a custom concatenated identity string
        Function<Employee, String> identityTransformer = worker -> 
            "Employee Name: " + worker.getName() + " | Department Section: " + worker.getDepartment();

        // Operational Requirement 3 and 5: Chain filtering logic with pipeline map transformations
        // Lazy evaluation scans data and includes only workers matching the specified age threshold
        int ageThresholdLimit = 30;
        List<String> processedStaffRecords = staffRegistry.stream()
                .filter(worker -> worker.getAge() > ageThresholdLimit)
                .map(identityTransformer)
                .collect(Collectors.toList());

        // Output results of filtered transformation pipelines
        System.out.println("\n--- Filtered Dynamic Records (Staff Age Above " + ageThresholdLimit + " Years) ---");
        
        // FIXED LINE 38: Using the proper Java method reference double colon syntax
        processedStaffRecords.forEach(System.out::println);

        // Operational Requirement 4: Calculate system average salary metrics using built-in terminal utilities
        OptionalDouble computedAverageSalary = staffRegistry.stream()
                .mapToDouble(Employee::getSalary)
                .average();

        System.out.println("\n--- Global Financial Calculations Summary ---");
        if (computedAverageSalary.isPresent()) {
            System.out.printf("Average Corporate Salary: $%,.2f\n", computedAverageSalary.getAsDouble());
        } else {
            System.out.println("Average Corporate Salary: Data unavailable or registry list empty.");
        }

        // Additional Feature: Parallel data chunk parsing and metric calculations
        // This enhances performance under large system loads without changing core state records
        double maximumSalaryRecord = staffRegistry.parallelStream()
                .mapToDouble(Employee::getSalary)
                .reduce(0.0, Math::max);

        System.out.printf("Bonus Metric - Peak System Compensation Level: $%,.2f\n", maximumSalaryRecord);
        System.out.println("=================================================");
    }
}
package stream1;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class StaffMemberData {

    public static List<StaffMember> getStaffMembers() {

        return Arrays.asList(

            new StaffMember(1, "John", "IT", "Senior Developer",
                95000, 32, "Male", "Dublin", "Ireland", 8,
                "Permanent", true, LocalDate.of(2018, 5, 10), 4.5,
                Arrays.asList("Java", "Spring Boot", "Microservices", "Kafka")),

            new StaffMember(2, "Alice", "HR", "HR Manager",
                75000, 35, "Female", "Cork", "Ireland", 10,
                "Permanent", true, LocalDate.of(2016, 3, 15), 4.8,
                Arrays.asList("Recruitment", "Communication", "Leadership")),

            new StaffMember(3, "Bob", "IT", "Junior Developer",
                45000, 25, "Male", "Dublin", "Ireland", 2,
                "Permanent", true, LocalDate.of(2023, 1, 20), 3.8,
                Arrays.asList("Java", "SQL", "Git")),

            new StaffMember(4, "David", "Finance", "Financial Analyst",
                65000, 29, "Male", "London", "UK", 5,
                "Contract", true, LocalDate.of(2020, 7, 12), 4.2,
                Arrays.asList("Excel", "SQL", "Financial Analysis")),

            new StaffMember(5, "Emma", "HR", "Recruiter",
                55000, 27, "Female", "Galway", "Ireland", 4,
                "Permanent", true, LocalDate.of(2021, 9, 5), 4.1,
                Arrays.asList("Recruitment", "Communication", "Excel")),

            new StaffMember(6, "Charlie", "IT", "Tech Lead",
                110000, 38, "Male", "Dublin", "Ireland", 12,
                "Permanent", true, LocalDate.of(2014, 6, 18), 4.9,
                Arrays.asList("Java", "Spring Boot", "AWS", "Docker", "Kubernetes")),

            new StaffMember(7, "Sophia", "Finance", "Accountant",
                60000, 30, "Female", "Cork", "Ireland", 6,
                "Permanent", true, LocalDate.of(2019, 2, 11), 4.3,
                Arrays.asList("Accounting", "Excel", "Taxation")),

            new StaffMember(8, "James", "IT", "Architect",
                125000, 42, "Male", "London", "UK", 18,
                "Permanent", true, LocalDate.of(2010, 4, 22), 4.7,
                Arrays.asList("Java", "Microservices", "AWS", "System Design")),

            new StaffMember(9, "Olivia", "HR", "HR Executive",
                48000, 24, "Female", "Dublin", "Ireland", 1,
                "Contract", true, LocalDate.of(2024, 2, 1), 3.5,
                Arrays.asList("Recruitment", "Communication")),

            new StaffMember(10, "Michael", "Finance", "Finance Manager",
                90000, 40, "Male", "Belfast", "UK", 15,
                "Permanent", true, LocalDate.of(2012, 8, 14), 4.6,
                Arrays.asList("Accounting", "Leadership", "Financial Analysis")),

            new StaffMember(11, "William", "IT", "Developer",
                70000, 29, "Male", "Galway", "Ireland", 5,
                "Contract", false, LocalDate.of(2020, 11, 10), 3.9,
                Arrays.asList("Java", "SQL", "Spring Boot")),

            new StaffMember(12, "Isabella", "Marketing", "Marketing Manager",
                85000, 36, "Female", "Dublin", "Ireland", 11,
                "Permanent", true, LocalDate.of(2015, 5, 19), 4.7,
                Arrays.asList("SEO", "Marketing", "Leadership", "Analytics")),

            new StaffMember(13, "Lucas", "Marketing", "SEO Specialist",
                52000, 28, "Male", "Cork", "Ireland", 4,
                "Permanent", true, LocalDate.of(2021, 4, 8), 4.0,
                Arrays.asList("SEO", "Google Analytics", "Content Writing")),

            new StaffMember(14, "Mia", "IT", "QA Engineer",
                68000, 31, "Female", "London", "UK", 7,
                "Permanent", true, LocalDate.of(2018, 9, 25), 4.4,
                Arrays.asList("Selenium", "Java", "JUnit", "API Testing")),

            new StaffMember(15, "Ethan", "Finance", "Auditor",
                58000, 26, "Male", "Dublin", "Ireland", 3,
                "Contract", false, LocalDate.of(2022, 6, 17), 3.7,
                Arrays.asList("Auditing", "Excel", "SQL")),

            new StaffMember(16, "Ava", "HR", "HR Manager",
                82000, 39, "Female", "Belfast", "UK", 14,
                "Permanent", true, LocalDate.of(2011, 3, 30), 4.9,
                Arrays.asList("Recruitment", "Leadership", "Payroll")),

            new StaffMember(17, "Daniel", "IT", "DevOps Engineer",
                88000, 34, "Male", "Dublin", "Ireland", 9,
                "Permanent", true, LocalDate.of(2017, 7, 21), 4.6,
                Arrays.asList("Docker", "Kubernetes", "AWS", "Jenkins", "Linux")),

            new StaffMember(18, "Charlotte", "Marketing", "Content Writer",
                45000, 25, "Female", "Galway", "Ireland", 2,
                "Contract", true, LocalDate.of(2023, 8, 14), 3.8,
                Arrays.asList("Content Writing", "SEO", "Social Media")),

            new StaffMember(19, "Henry", "Finance", "Financial Analyst",
                72000, 33, "Male", "London", "UK", 8,
                "Permanent", true, LocalDate.of(2017, 10, 5), 4.5,
                Arrays.asList("Excel", "SQL", "Financial Analysis")),

            new StaffMember(20, "Amelia", "IT", "Senior Developer",
                95000, 32, "Female", "Cork", "Ireland", 8,
                "Permanent", true, LocalDate.of(2018, 12, 3), 4.5,
                Arrays.asList("Java", "Spring Boot", "Kafka", "MongoDB")),

            new StaffMember(21, "Oliver", "Sales", "Sales Manager",
                85000, 37, "Male", "Dublin", "Ireland", 12,
                "Permanent", true, LocalDate.of(2014, 2, 10), 4.6,
                Arrays.asList("Sales", "Negotiation", "CRM", "Leadership")),

            new StaffMember(22, "Grace", "Sales", "Sales Executive",
                48000, 26, "Female", "Cork", "Ireland", 3,
                "Permanent", true, LocalDate.of(2022, 3, 15), 4.1,
                Arrays.asList("Sales", "Communication", "CRM")),

            new StaffMember(23, "Noah", "IT", "Data Engineer",
                92000, 33, "Male", "London", "UK", 7,
                "Permanent", true, LocalDate.of(2019, 6, 20), 4.8,
                Arrays.asList("Python", "SQL", "Spark", "Kafka", "AWS")),

            new StaffMember(24, "Emily", "Finance", "Accountant",
                60000, 28, "Female", "Galway", "Ireland", 4,
                "Permanent", true, LocalDate.of(2021, 1, 12), 4.0,
                Arrays.asList("Accounting", "Excel", "Taxation")),

            new StaffMember(25, "Liam", "Marketing", "SEO Specialist",
                52000, 27, "Male", "Dublin", "Ireland", 3,
                "Contract", false, LocalDate.of(2022, 9, 1), 3.6,
                Arrays.asList("SEO", "Google Analytics", "Social Media")),

            new StaffMember(26, "Ella", "IT", "Backend Developer",
                78000, 30, "Female", "Cork", "Ireland", 6,
                "Permanent", true, LocalDate.of(2020, 5, 17), 4.3,
                Arrays.asList("Java", "Spring Boot", "REST API", "PostgreSQL")),

            new StaffMember(27, "Mason", "Sales", "Sales Executive",
                55000, 29, "Male", "London", "UK", 5,
                "Contract", true, LocalDate.of(2020, 10, 8), 4.2,
                Arrays.asList("Sales", "Negotiation", "CRM")),

            new StaffMember(28, "Harper", "HR", "Recruiter",
                55000, 31, "Female", "Dublin", "Ireland", 6,
                "Permanent", true, LocalDate.of(2019, 11, 22), 4.4,
                Arrays.asList("Recruitment", "Communication", "Payroll")),

            new StaffMember(29, "Logan", "IT", "Cloud Engineer",
                98000, 35, "Male", "Belfast", "UK", 10,
                "Permanent", true, LocalDate.of(2016, 4, 14), 4.7,
                Arrays.asList("AWS", "Docker", "Kubernetes", "Terraform", "Linux")),

            new StaffMember(30, "Evelyn", "Marketing", "Marketing Executive",
                58000, 29, "Female", "Galway", "Ireland", 5,
                "Permanent", true, LocalDate.of(2020, 8, 19), 4.2,
                Arrays.asList("Marketing", "SEO", "Content Writing", "Analytics"))

        );
    }
}


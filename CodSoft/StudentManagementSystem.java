import java.util.*;
import java.io.*;

class Student {

    private String name;
    private int rollNo;
    private String department;
    private String yearSemester;
    private double cgpa;
    private String phoneNumber;
    private String email;

    public Student(String name, int rollNo, String department,
                   String yearSemester, double cgpa,
                   String phoneNumber, String email) {

        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
        this.yearSemester = yearSemester;
        this.cgpa = cgpa;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getDepartment() {
        return department;
    }

    public String getYearSemester() {
        return yearSemester;
    }

    public double getCgpa() {
        return cgpa;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYearSemester(String yearSemester) {
        this.yearSemester = yearSemester;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo +
                ", Name: " + name +
                ", Department: " + department +
                ", Year/Sem: " + yearSemester +
                ", CGPA: " + cgpa +
                ", Phone: " + phoneNumber +
                ", Email: " + email;
    }
}

public class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    private final String FILE_NAME = "students.txt";

    public void addStudent() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter Roll Number: ");
        int rollNo = Integer.parseInt(sc.nextLine());

        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                System.out.println("Roll Number already exists.");
                return;
            }
        }

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Year/Semester: ");
        String yearSemester = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = Double.parseDouble(sc.nextLine());

        if (cgpa < 0 || cgpa > 10) {
            System.out.println("CGPA must be between 0 and 10.");
            return;
        }

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        if (phone.length() != 10) {
            System.out.println("Phone number must contain 10 digits.");
            return;
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        if (!email.contains("@")) {
            System.out.println("Invalid Email.");
            return;
        }

        Student student = new Student(
                name,
                rollNo,
                department,
                yearSemester,
                cgpa,
                phone,
                email
        );

        students.add(student);

        System.out.println("Student Added Successfully.");
    }

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        System.out.println("\n===== Student List =====");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void searchStudent() {

        System.out.print("Enter Roll Number: ");
        int rollNo = Integer.parseInt(sc.nextLine());

        for (Student student : students) {

            if (student.getRollNo() == rollNo) {
                System.out.println("\nStudent Found:");
                System.out.println(student);
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public void editStudent() {

        System.out.print("Enter Roll Number to Edit: ");
        int rollNo = Integer.parseInt(sc.nextLine());

        for (Student student : students) {

            if (student.getRollNo() == rollNo) {

                System.out.print("New Name: ");
                student.setName(sc.nextLine());

                System.out.print("New Department: ");
                student.setDepartment(sc.nextLine());

                System.out.print("New Year/Semester: ");
                student.setYearSemester(sc.nextLine());

                System.out.print("New CGPA: ");
                student.setCgpa(
                        Double.parseDouble(sc.nextLine()));

                System.out.print("New Phone Number: ");
                student.setPhoneNumber(sc.nextLine());

                System.out.print("New Email: ");
                student.setEmail(sc.nextLine());

                System.out.println("Student Updated Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public void deleteStudent() {

        System.out.print("Enter Roll Number to Delete: ");
        int rollNo = Integer.parseInt(sc.nextLine());

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {

            Student student = iterator.next();

            if (student.getRollNo() == rollNo) {
                iterator.remove();
                System.out.println("Student Deleted Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public void saveToFile() {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(FILE_NAME));

            for (Student s : students) {

                bw.write(
                        s.getName() + "," +
                        s.getRollNo() + "," +
                        s.getDepartment() + "," +
                        s.getYearSemester() + "," +
                        s.getCgpa() + "," +
                        s.getPhoneNumber() + "," +
                        s.getEmail()
                );

                bw.newLine();
            }

            bw.close();

            System.out.println("Data Saved Successfully.");

        } catch (IOException e) {
            System.out.println("Error Saving File.");
        }
    }

    public void loadFromFile() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FILE_NAME));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Student student =
                        new Student(
                                data[0],
                                Integer.parseInt(data[1]),
                                data[2],
                                data[3],
                                Double.parseDouble(data[4]),
                                data[5],
                                data[6]
                        );

                students.add(student);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error Loading File.");
        }
    }

    public static void main(String[] args) {

        StudentManagementSystem sms =
                new StudentManagementSystem();

        sms.loadFromFile();

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Edit Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");

            choice =
                    Integer.parseInt(
                            sms.sc.nextLine());

            switch (choice) {

                case 1:
                    sms.addStudent();
                    break;

                case 2:
                    sms.searchStudent();
                    break;

                case 3:
                    sms.editStudent();
                    break;

                case 4:
                    sms.deleteStudent();
                    break;

                case 5:
                    sms.displayStudents();
                    break;

                case 6:
                    sms.saveToFile();
                    break;

                case 7:
                    sms.saveToFile();
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);
    }
}
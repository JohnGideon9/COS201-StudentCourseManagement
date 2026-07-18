import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class Main {

    static Scanner input = new Scanner(System.in);

    static Course[] courses = new Course[100];
    static int courseCount = 0;

    public static void main(String[] args) {

        while (true) {

            System.out.println("1. Add Course");
System.out.println("2. View All Courses");
System.out.println("3. Search Course");
System.out.println("4. Compute Total Units");
System.out.println("5. Save to File");
System.out.println("6. Load from File");
System.out.println("7. Exit");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addCourse();
                    break;

                case 2:
                    viewCourses();
                    break;

                case 3:
                    searchCourse();
                    break;

                case 4:
                    totalUnits();
                    break;

                case 5:
    saveToFile();
    break;

case 6:
    loadFromFile();
    break;

case 7:
    System.out.println("Thank you for using the Student Course Management System.");
    input.close();
    return;

default:
    System.out.println("Invalid choice.");

                break;
}

}

}
    public static void addCourse() {

        System.out.print("Course Code: ");
        String code = input.nextLine();

        System.out.print("Course Title: ");
        String title = input.nextLine();

        System.out.print("Course Unit: ");
        int unit = input.nextInt();
        input.nextLine();

        courses[courseCount] = new Course(code, title, unit);
        courseCount++;

        System.out.println("Course added successfully.");
    }
        public static void viewCourses() {

        if (courseCount == 0) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== ALL COURSES =====");

        for (int i = 0; i < courseCount; i++) {
            courses[i].displayCourse();
        }
    }

    public static void searchCourse() {

        if (courseCount == 0) {
            System.out.println("No courses available.");
            return;
        }

        System.out.print("Enter Course Code: ");
        String searchCode = input.nextLine();

        boolean found = false;

        for (int i = 0; i < courseCount; i++) {

            if (courses[i].courseCode.equalsIgnoreCase(searchCode)) {

                System.out.println("\nCourse Found");
                courses[i].displayCourse();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Course not found.");
        }
    }

    public static void totalUnits() {

        int total = 0;

        for (int i = 0; i < courseCount; i++) {
            total += courses[i].courseUnit;
        }

        System.out.println("Total Course Units = " + total);
    }
public static void saveToFile() {

    try {

        PrintWriter writer = new PrintWriter(new FileWriter("courses.txt"));

        for (int i = 0; i < courseCount; i++) {

            writer.println(courses[i].courseCode);
            writer.println(courses[i].courseTitle);
            writer.println(courses[i].courseUnit);

        }

        writer.close();

        System.out.println("Courses saved successfully.");

    } catch (IOException e) {

        System.out.println("Error saving file.");

    }

}public static void loadFromFile() {

    try {

        Scanner fileScanner = new Scanner(new File("courses.txt"));

        courseCount = 0;

        while (fileScanner.hasNext()) {

            String code = fileScanner.nextLine();
            String title = fileScanner.nextLine();
            int unit = Integer.parseInt(fileScanner.nextLine());

            courses[courseCount] = new Course(code, title, unit);
            courseCount++;

        }

        fileScanner.close();

        System.out.println("Courses loaded successfully.");

    } catch (Exception e) {

        System.out.println("Error loading file.");

    }

}
}
public class Course {

    String courseCode;
    String courseTitle;
    int courseUnit;

    public Course(String courseCode, String courseTitle, int courseUnit) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.courseUnit = courseUnit;
    }

    public void displayCourse() {
        System.out.println("---------------------------");
        System.out.println("Course Code : " + courseCode);
        System.out.println("Course Title: " + courseTitle);
        System.out.println("Course Unit : " + courseUnit);
    }
}
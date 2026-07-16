import java.util.*;
public class  Array_list
 {
        public static void main(String[] args) 
   {
        // Creating a list of courses
        List<String> courses = new ArrayList<>();

        // Adding courses to the list
        courses.add("Data Structures");
        courses.add("Algorithms");
        courses.add("Operating Systems");
        courses.add("DBMS");
        courses.add("Machine Learning");

        // Printing the original list of courses
        System.out.println("Original list: " + courses);

        // Updating the course at index 2
        courses.set(2, "Computer Networks");

        // Printing the updated list of courses
        System.out.println("Updated list: " + courses);
    }
}

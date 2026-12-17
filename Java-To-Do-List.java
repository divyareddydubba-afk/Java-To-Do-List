

import java.util.ArrayList;

public class TodoList {
    public static void main(String[] args) {

        ArrayList<String> tasks = new ArrayList<>();

        tasks.add("Learn Java");
        tasks.add("Practice coding");
        tasks.add("Complete assignments");

        System.out.println("My Tasks:");

        for (String task : tasks) {
            System.out.println("- " + task);
        }

        tasks.remove("Practice coding");

        System.out.println("\nUpdated Tasks:");

        for (String task : tasks) {
            System.out.println("- " + task);
        }
    }
}

My Tasks:
- Learn Java
- Practice coding
- Complete assignments

Updated Tasks:
- Learn Java
- Complete assignments

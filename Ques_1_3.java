import java.util.*;

class ListEmptyEx extends Exception {
    public ListEmptyEx(String msg) {
        super(msg);
    }
}

class ColDemo {
    private List<String> names = new ArrayList<>();

    public void add(String name) {
        names.add(name);
        System.out.println("Added: " + name);
    }

    public void remove(String name) {
        if (names.remove(name))
            System.out.println("Removed: " + name);
        else
            System.out.println("Name not found!");
    }

    // Display names
    public void display() throws ListEmptyEx {
        if (names.isEmpty())
            throw new ListEmptyEx("List is empty!");
        Collections.sort(names);
        System.out.println("Names: " + names);
    }

    // Run method
    public void run(Scanner sc) {
        System.out.println("Enter names (type 'done' to stop):");
        while (true) {
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("done"))
                break;
            add(name);
        }

        try {
            display();
        } catch (ListEmptyEx e) {
            System.out.println("Error: " + e.getMessage());
        }

        if (!names.isEmpty()) {
            System.out.print("Enter a name to remove: ");
            remove(sc.nextLine());
        }

        try {
            display();
        } catch (ListEmptyEx e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

class ExDemo {
    public void run(Scanner sc) {
        List<Integer> nums = new ArrayList<>();
        System.out.println("Enter numbers (type 'done' to stop):");

        while (true) {
            String input = sc.nextLine();
            if (input.equals("done"))
                break;
            try {
                nums.add(Integer.parseInt(input));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Try again.");
            }
        }
        avg(nums);
    }

    // Calculate average
    private void avg(List<Integer> nums) {
        try {
            if (nums.isEmpty())
                throw new ArithmeticException("No numbers entered!");
            int sum = 0;
            for (int n : nums)
                sum += n;
            System.out.println("Average: " + (sum / (double) nums.size()));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1; 

        while (choice != 0) {
            System.out.println("\n1. Collection Demo"); 
            System.out.println("2. Exception Demo");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    ColDemo col = new ColDemo();
                    col.run(sc);
                    break;

                case 2:
                    ExDemo ex = new ExDemo();
                    ex.run(sc);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();

    }
}

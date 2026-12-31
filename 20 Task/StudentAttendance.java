import java.util.Scanner;
import java.util.ArrayList;

class StudentAttendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int add = sc.nextInt();
        int remove = sc.nextInt();
        int search = sc.nextInt();

        list.add(add);
        System.out.println("Student Added: " + add);

        if (list.remove(Integer.valueOf(remove))) {
            System.out.println("Student Removed: " + remove);
        }

        if (list.contains(search)) {
            System.out.println("Student " + search + " is Present");
        } else {
            System.out.println("Student " + search + " is Absent");
        }

        System.out.println("Final Attendance: " + list);
    }
}
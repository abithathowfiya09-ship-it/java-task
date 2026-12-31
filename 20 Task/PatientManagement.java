import java.util.ArrayList;
import java.util.Scanner;

class Patient {

    String id;
    String name;
    int age;

    Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}

class PatientManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Patient> list = new ArrayList<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            String id = sc.next();
            String name = sc.next();
            int age = sc.nextInt();

            list.add(new Patient(id, name, age));
        }

        String search = sc.next();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(search)) {
                System.out.print("Patient Found: ");
                list.get(i).display();
            }
        }

        String update = sc.next();
        int newAge = sc.nextInt();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(update)) {
                list.get(i).age = newAge;
                System.out.println("Patient Updated Successfully");
            }
        }

        String remove = sc.next();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(remove)) {
                list.remove(i);
                System.out.println("Patient Removed Successfully");
                break;
            }
        }

        System.out.println("Final Patient List:");

        for (int i = 0; i < list.size(); i++) {
            list.get(i).display();
        }

        sc.close();
    }
}